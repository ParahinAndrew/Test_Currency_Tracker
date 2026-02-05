package test.currency.tracker.core.data

import kotlinx.coroutines.flow.Flow
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.data.local.database.FavoriteCurrencyPairEntity
import test.currency.tracker.core.data.network.dto.LatestRatesResponse

interface CurrencyRepository {

    fun getAllRates(
        base: Currency
    ): Flow<Result<LatestRatesResponse>>

    fun getRate(
        base: Currency,
        symbols: Currency
    ): Flow<Result<LatestRatesResponse>>

    fun observeFavorites(): Flow<List<FavoriteCurrencyPairEntity>>

    suspend fun addToFavorites(
        base: Currency,
        target: Currency,
        lastQuote: Double?
    )

    suspend fun removeFromFavorites(
        base: Currency,
        target: Currency
    )

    fun isFavorite(
        base: Currency,
        target: Currency
    ): Boolean

}