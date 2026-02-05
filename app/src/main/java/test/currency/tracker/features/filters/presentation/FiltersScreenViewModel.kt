package test.currency.tracker.features.filters.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import test.currency.tracker.core.common.SortOption
import test.currency.tracker.features.filters.domain.FilterUseCases
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenAction
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenSideEffect
import test.currency.tracker.features.filters.presentation.mvi.FiltersScreenState
import javax.inject.Inject

@HiltViewModel
class FiltersScreenViewModel @Inject constructor(
    private val filterUseCases: FilterUseCases
) : ViewModel(), ContainerHost<FiltersScreenState, FiltersScreenSideEffect> {

    override val container = container<FiltersScreenState, FiltersScreenSideEffect>(
        FiltersScreenState()
    ) {
        viewModelScope.launch {
            filterUseCases.getSortOptionFlow()
                .collect { sortOption ->
                    reduce { state.copy(selectedSort = sortOption) }
                }
        }
    }

    fun dispatch(action: FiltersScreenAction) = intent {
        when (action) {

            is FiltersScreenAction.SelectSort -> {
                selectSort(action.option)
            }

            FiltersScreenAction.ApplyFilters -> {
                applyFilters()
            }

            FiltersScreenAction.ToBack -> {
                postSideEffect(FiltersScreenSideEffect.NavigateBack)
            }
        }
    }

    private fun selectSort(option: SortOption) = intent {
        reduce {
            state.copy(selectedSort = option)
        }
    }

    private fun applyFilters() = intent {
        filterUseCases.setSortOption(state.selectedSort)
        postSideEffect(FiltersScreenSideEffect.NavigateBack)
    }

}
