package test.currency.tracker.core.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteCurrencyDao {

    @Query("SELECT * FROM favorite_currency_pairs")
    fun observeAll(): Flow<List<FavoriteCurrencyPairEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pair: FavoriteCurrencyPairEntity)

    @Query(
        """
        DELETE FROM favorite_currency_pairs
        WHERE baseCurrency = :base
        AND targetCurrency = :target
        """
    )
    suspend fun delete(
        base: String,
        target: String
    )

    @Query(
        """
        SELECT EXISTS(
            SELECT 1 FROM favorite_currency_pairs
            WHERE baseCurrency = :base
            AND targetCurrency = :target
        )
        """
    )
    fun isFavorite(
        base: String,
        target: String
    ): Boolean

}