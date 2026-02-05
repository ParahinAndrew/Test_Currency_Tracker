package test.currency.tracker.features.currencies.domain

import test.currency.tracker.core.common.Currency

data class CurrencyRate(
    val currency: Currency,
    val rate: Double,
    val isFavorite: Boolean
)
