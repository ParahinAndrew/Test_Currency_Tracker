package test.currency.tracker.features.filters.presentation.mvi

import test.currency.tracker.core.common.SortOption

sealed interface FiltersScreenAction {

    data class SelectSort(val option: SortOption) : FiltersScreenAction

    object ApplyFilters : FiltersScreenAction
    object ToBack : FiltersScreenAction
}

