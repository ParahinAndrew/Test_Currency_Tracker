package test.currency.tracker.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        FavoriteCurrencyPairEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FavoritesDatabase : RoomDatabase() {

    abstract fun favoriteCurrencyDao(): FavoriteCurrencyDao
}