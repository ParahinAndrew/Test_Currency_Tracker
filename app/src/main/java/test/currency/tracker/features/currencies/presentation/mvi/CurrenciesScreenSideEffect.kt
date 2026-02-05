package test.currency.tracker.features.currencies.presentation.mvi

sealed interface CurrenciesScreenSideEffect {
    object NavigateToFilter : CurrenciesScreenSideEffect
    data class ShowError(val msg: String) : CurrenciesScreenSideEffect
}