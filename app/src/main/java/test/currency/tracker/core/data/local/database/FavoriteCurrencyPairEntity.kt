package test.currency.tracker.core.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(
    tableName = "favorite_currency_pairs"
)
data class FavoriteCurrencyPairEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val baseCurrency: String,
    val targetCurrency: String,

    val lastQuote: Double? = null,
)
