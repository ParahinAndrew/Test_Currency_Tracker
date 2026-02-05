package test.currency.tracker.features.currencies.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import test.currency.tracker.core.common.Currency
import test.currency.tracker.features.currencies.domain.CurrenciesUseCases
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenAction
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenSideEffect
import test.currency.tracker.features.currencies.presentation.mvi.CurrenciesScreenState
import javax.inject.Inject


@HiltViewModel
class CurrenciesScreenViewModel @Inject constructor(
    private val currenciesUseCases: CurrenciesUseCases
) : ViewModel(), ContainerHost<CurrenciesScreenState, CurrenciesScreenSideEffect> {

    override val container = container<CurrenciesScreenState, CurrenciesScreenSideEffect>(
        CurrenciesScreenState()
    )

    init {
        observeBaseCurrency()
    }

    fun dispatch(action: CurrenciesScreenAction) = intent {
        when (action) {

            is CurrenciesScreenAction.SelectCurrency -> {
                currenciesUseCases.setBaseCurrency(action.currency)
                loadCurrenciesRates()
            }

            CurrenciesScreenAction.ToggleDropdown -> {
                reduce {
                    state.copy(
                        isDropdownExpanded = !state.isDropdownExpanded
                    )
                }
            }

            CurrenciesScreenAction.NavigateToFilter -> {
                postSideEffect(CurrenciesScreenSideEffect.NavigateToFilter)
            }

            is CurrenciesScreenAction.RemoveFromFavorites -> {
                toggleFavorite(
                    action.base,
                    action.target
                )
            }

            CurrenciesScreenAction.LoadCurrenciesRates -> {
                loadCurrenciesRates()
            }
        }
    }


    private fun observeBaseCurrency() = intent {
        currenciesUseCases.getBaseCurrencyFlow()
            .collect { currency ->
                reduce { state.copy(selectedCurrency = currency) }
            }
    }

    private fun loadCurrenciesRates() = intent {
        currenciesUseCases.getCurrenciesRates()
            .collect { result ->
                result.onSuccess { list ->
                    reduce {
                        state.copy(currencies = list)
                    }
                }.onFailure {
                    postSideEffect(
                        CurrenciesScreenSideEffect.ShowError(
                            it.message ?: "Не удалось загрузить курсы валют"
                        )
                    )
                }
            }
    }

    private fun toggleFavorite(
        base: Currency,
        target: Currency
    ) = intent {
        val isCurrentlyFavorite = currenciesUseCases.isFavorite(base, target)
        if (isCurrentlyFavorite) {
            currenciesUseCases.removeFromFavorites(base, target)
        } else {
            val rate = state.currencies.find { it.currency == target }?.rate
            currenciesUseCases.addToFavorites(base, target, rate)
        }

        reduce {
            val updatedList = state.currencies.map {
                if (it.currency == target) it.copy(isFavorite = !isCurrentlyFavorite)
                else it
            }
            state.copy(currencies = updatedList)
        }
    }

}
