package com.embot.capitole.core.data.local

import com.embot.capitole.core.data.models.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDatasource @Inject constructor(
    private val productDao: ProductDao
) {

    fun fetchFavoriteProducts(): Flow<List<FavoriteEntity>> = productDao.fetchFavorites()

    fun fetchFavoriteIds(): Flow<List<Int>> = productDao.fetchFavoritesIds()

    suspend fun addToFavorite(entity: FavoriteEntity): Result<Unit> {
        return try {
            productDao.insertFavorite(entity)
            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    suspend fun removeFromFavorite(id: Int): Result<Unit> {
        return try {
            productDao.deleteFavorite(id)
            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}