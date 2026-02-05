package test.currency.tracker.features.filters.presentation.mvi

sealed interface FiltersScreenSideEffect {
    object NavigateBack : FiltersScreenSideEffect
}
