package test.currency.tracker.features.filters.presentation.mvi

import test.currency.tracker.core.common.SortOption

data class FiltersScreenState(
    val selectedSort: SortOption = SortOption.CODE_A_Z
)