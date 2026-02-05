package test.currency.tracker.features.favorites.domain

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import test.currency.tracker.core.common.Currency
import test.currency.tracker.core.data.CurrencyRepository
import test.currency.tracker.core.data.local.database.FavoriteCurrencyPairEntity
import javax.inject.Inject

class FavoritesUseCases @Inject constructor(
    private val repository: CurrencyRepository
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    fun getAllFavoritesFlow(): Flow<List<FavoriteCurrencyPairEntity>> =
        repository.observeFavorites()
            .flatMapLatest { favorites ->
                val flows = favorites.map { favorite ->
                    repository.getRate(
                        base = Currency.fromString(favorite.baseCurrency),
                        symbols = Currency.fromString(favorite.targetCurrency)
                    ).map { result ->
                        result.getOrNull()?.rates?.get(favorite.targetCurrency)
                            ?.let { lastQuote ->
                                favorite.copy(lastQuote = lastQuote)
                            } ?: favorite
                    }
                }
                combine(flows) { it.toList() }
            }

    suspend fun removeFromFavorites(
        base: Currency,
        target: Currency
    ) {
        repository.removeFromFavorites(base, target)
    }

}