package test.currency.tracker.features.favorites.presentation.mvi

import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.data.local.database.FavoriteCurrencyPairEntity

data class FavoritesScreenState(
    val favoriteItems: List<FavoriteCurrencyPairEntity> = emptyList()
)