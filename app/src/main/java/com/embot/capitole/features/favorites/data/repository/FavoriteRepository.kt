package com.embot.capitole.features.favorites.data.repository

import com.embot.capitole.core.data.models.app.Product
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {

    fun getFavoriteProducts(): Flow<List<Product>>
    fun getFavoritesIds(): Flow<List<Int>>
    suspend fun saveProduct(entity: Product)
    suspend fun removeProduct(id: Int)
}
