package test.currency.tracker.features.currencies.presentation.mvi

import test.currency.tracker.core.common.Currency

sealed interface CurrenciesScreenAction {
    data object LoadCurrenciesRates : CurrenciesScreenAction
    data class SelectCurrency(val currency: Currency) : CurrenciesScreenAction

    data object ToggleDropdown : CurrenciesScreenAction

    data class RemoveFromFavorites(val base: Currency, val target: Currency) : CurrenciesScreenAction

    data object NavigateToFilter : CurrenciesScreenAction
}