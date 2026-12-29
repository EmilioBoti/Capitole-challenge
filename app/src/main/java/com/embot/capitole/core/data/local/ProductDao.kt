package com.embot.capitole.core.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.embot.capitole.core.data.models.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Query("SELECT * FROM FAVORITES")
    fun fetchFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT id FROM FAVORITES")
    fun fetchFavoritesIds(): Flow<List<Int>>

    @Insert(entity = FavoriteEntity::class, onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(entity: FavoriteEntity)

    @Query("DELETE FROM FAVORITES WHERE id = :id")
    suspend fun deleteFavorite(id: Int)

}
