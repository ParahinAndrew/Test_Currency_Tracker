package test.currency.tracker.features.currencies.presentation.mvi

import test.currency.tracker.core.common.Currency
import test.currency.tracker.features.currencies.domain.CurrencyRate

data class CurrenciesScreenState(
    val currencies: List<CurrencyRate> = emptyList(),
    val selectedCurrency: Currency = Currency.USD,
    val isDropdownExpanded: Boolean = false
)