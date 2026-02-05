package test.currency.tracker.features.filters.domain

import kotlinx.coroutines.flow.Flow
import test.currency.tracker.core.common.SortOption
import test.currency.tracker.core.data.local.datastore.FilterStateDataStore
import javax.inject.Inject

class FilterUseCases @Inject constructor(
    private val filterStateDataStore: FilterStateDataStore
) {

    fun getSortOptionFlow(): Flow<SortOption> = filterStateDataStore.observeSort()

    suspend fun setSortOption(newSort: SortOption) = filterStateDataStore.setSort(newSort)

}