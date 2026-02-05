package test.currency.tracker.features.favorites.presentation.mvi

sealed interface FavoritesScreenAction {
    data class RemoveFavorite(val base: String, val target: String) : FavoritesScreenAction
}