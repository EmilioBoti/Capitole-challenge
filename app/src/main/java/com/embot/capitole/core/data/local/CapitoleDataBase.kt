package com.embot.capitole.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.embot.capitole.core.data.models.entity.FavoriteEntity

@Database(
    entities = [FavoriteEntity::class],
    exportSchema = true,
    version = 1
)
abstract class CapitoleDataBase: RoomDatabase() {

    abstract fun productDao(): ProductDao

}