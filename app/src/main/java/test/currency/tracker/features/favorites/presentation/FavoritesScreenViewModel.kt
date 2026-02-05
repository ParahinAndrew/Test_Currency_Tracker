package test.currency.tracker.features.favorites.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import test.currency.tracker.core.common.Currency
import test.currency.tracker.features.favorites.domain.FavoritesUseCases
import test.currency.tracker.features.favorites.presentation.mvi.FavoritesScreenAction
import test.currency.tracker.features.favorites.presentation.mvi.FavoritesScreenSideEffect
import test.currency.tracker.features.favorites.presentation.mvi.FavoritesScreenState
import javax.inject.Inject

@HiltViewModel
class FavoritesScreenViewModel @Inject constructor(
    private val favoritesUseCases: FavoritesUseCases
) : ViewModel(), ContainerHost<FavoritesScreenState, FavoritesScreenSideEffect> {

    override val container = container<FavoritesScreenState, FavoritesScreenSideEffect>(
        FavoritesScreenState()
    )

    init {
        observeFavorites()
    }

    fun dispatch(action: FavoritesScreenAction) {
        when (action) {
            is FavoritesScreenAction.RemoveFavorite -> {
                removeFavorite(action.base, action.target)
            }
        }
    }

    private fun observeFavorites() = intent {
        favoritesUseCases.getAllFavoritesFlow()
            .collect { favorites ->
                reduce {
                    state.copy(favoriteItems = favorites)
                }
            }
    }

    private fun removeFavorite(
        base: String,
        target: String
    ) = intent {
        favoritesUseCases.removeFromFavorites(
            base = Currency.fromString(base),
            target = Currency.fromString(target)
        )

        reduce {
            val updatedList = state.favoriteItems.filter {
                !(it.baseCurrency == base && it.targetCurrency == target)
            }
            state.copy(favoriteItems = updatedList)
        }
    }

}