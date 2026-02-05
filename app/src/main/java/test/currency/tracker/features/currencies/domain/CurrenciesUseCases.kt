package test.currency.tracker.features.currencies.domain

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.common.SortOption
import test.currency.tracker.core.data.CurrencyRepository
import test.currency.tracker.core.data.local.datastore.FilterStateDataStore
import javax.inject.Inject

class CurrenciesUseCases @Inject constructor(
    private val repository: CurrencyRepository,
    private val filterStateDataStore: FilterStateDataStore
) {

    fun getCurrenciesRates(): Flow<Result<List<CurrencyRate>>> = flow {
        val base = filterStateDataStore.getCheckedCurrency()
        val sortOption = filterStateDataStore.getSort()

        repository.getAllRates(base).collect { result ->
            val sortedResult = result.fold(
                onSuccess = { response ->
                    val ratesList = response.rates.mapNotNull { (code, value) ->
                        runCatching { Currency.valueOf(code) }.getOrNull()?.let { currency ->
                            CurrencyRate(
                                currency = currency,
                                rate = value,
                                isFavorite = repository.isFavorite(base, currency)
                            )
                        }
                    }

                    val sortedList = when (sortOption) {
                        SortOption.CODE_A_Z -> ratesList.sortedBy { it.currency.name }
                        SortOption.CODE_Z_A -> ratesList.sortedByDescending { it.currency.name }
                        SortOption.QUOTE_ASC -> ratesList.sortedBy { it.rate }
                        SortOption.QUOTE_DESC -> ratesList.sortedByDescending { it.rate }
                    }

                    Result.success(sortedList)
                },
                onFailure = { throwable ->
                    Result.failure(throwable)
                }
            )

            emit(sortedResult)
        }
    }.flowOn(Dispatchers.IO)

    fun getBaseCurrencyFlow() = filterStateDataStore.observeCheckedCurrency().flowOn(Dispatchers.IO)

    suspend fun removeFromFavorites(
        base: Currency,
        target: Currency
    ) {
        repository.removeFromFavorites(base, target)
    }

    suspend fun addToFavorites(base: Currency, target: Currency, lastQuote: Double?) {
        repository.addToFavorites(base, target, lastQuote)
    }


    suspend fun setBaseCurrency(currency: Currency) {
        withContext(Dispatchers.IO) {
            filterStateDataStore.setCheckedCurrency(currency)
        }
    }

    suspend fun isFavorite(base: Currency, target: Currency): Boolean {
        return repository.isFavorite(base, target)
    }



}