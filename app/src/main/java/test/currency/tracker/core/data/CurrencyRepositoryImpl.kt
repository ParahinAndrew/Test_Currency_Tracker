package test.currency.tracker.core.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.common.safeCall
import test.currency.tracker.core.common.toSymbolsParam
import test.currency.tracker.core.data.local.database.FavoriteCurrencyDao
import test.currency.tracker.core.data.local.database.FavoriteCurrencyPairEntity
import test.currency.tracker.core.data.network.MainApi
import test.currency.tracker.core.data.network.dto.LatestRatesResponse
import javax.inject.Inject

class CurrencyRepositoryImpl @Inject constructor(
    private val api: MainApi,
    private val currencyDao: FavoriteCurrencyDao
) : CurrencyRepository {

    override fun getAllRates(
        base: Currency
    ): Flow<Result<LatestRatesResponse>> = flow {

        emit(
            safeCall {
                val response = api.getLatestRates(
                    base = base.name,
                    symbols = base.toSymbolsParam()
                )

                if (!response.success) {
                    error("API returned success = false")
                }

                response
            }
        )

    }.flowOn(Dispatchers.IO)

    override fun getRate(
        base: Currency,
        symbols: Currency
    ): Flow<Result<LatestRatesResponse>> = flow {

        emit(
            safeCall {
                val response = api.getLatestRates(
                    base = base.name,
                    symbols = symbols.name
                )

                if (!response.success) {
                    error("API returned success = false")
                }

                response
            }
        )

    }.flowOn(Dispatchers.IO)

    override fun observeFavorites(): Flow<List<FavoriteCurrencyPairEntity>> =
        currencyDao.observeAll()


    override suspend fun addToFavorites(
        base: Currency,
        target: Currency,
        lastQuote: Double?
    ) {
        currencyDao.insert(
            FavoriteCurrencyPairEntity(
                baseCurrency = base.name,
                targetCurrency = target.name,
                lastQuote = lastQuote
            )
        )
    }

    override suspend fun removeFromFavorites(
        base: Currency,
        target: Currency
    ) {
        currencyDao.delete(base.name, target.name)
    }

    override fun isFavorite(
        base: Currency,
        target: Currency
    ): Boolean {
        return currencyDao.isFavorite(base.name, target.name)
    }

}