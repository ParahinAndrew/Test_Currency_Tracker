package test.currency.tracker.core.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.common.SortOption
import javax.inject.Inject

class FilterStateDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private val SORT = stringPreferencesKey("filter_sort")
        private val CHECKED_VALUE = stringPreferencesKey("filter_value_checked")
    }

    fun observeSort(): Flow<SortOption> =
        dataStore.data.map { preferences ->
            preferences[SORT]
                ?.let { runCatching { SortOption.valueOf(it) }.getOrNull() }
                ?: SortOption.CODE_A_Z
        }

    suspend fun setSort(option: SortOption) {
        dataStore.edit { preferences ->
            preferences[SORT] = option.name
        }
    }

    suspend fun getSort(): SortOption =
        dataStore.data.map { preferences ->
            preferences[SORT]
                ?.let { runCatching { SortOption.valueOf(it) }.getOrNull() }
                ?: SortOption.CODE_A_Z
        }.first()


    fun observeCheckedCurrency(): Flow<Currency> =
        dataStore.data.map { preferences ->
            preferences[CHECKED_VALUE]
                ?.let { runCatching { Currency.valueOf(it) }.getOrNull() }
                ?: Currency.USD
        }

    suspend fun setCheckedCurrency(currency: Currency) {
        dataStore.edit { preferences ->
            preferences[CHECKED_VALUE] = currency.name
        }
    }

    suspend fun getCheckedCurrency(): Currency =
        dataStore.data.map { preferences ->
            preferences[CHECKED_VALUE]
                ?.let { runCatching { Currency.valueOf(it) }.getOrNull() }
                ?: Currency.USD
        }.first()

}