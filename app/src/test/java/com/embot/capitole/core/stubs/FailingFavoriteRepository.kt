package com.embot.capitole.core.stubs

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FailingFavoriteRepository(
    private val exception: Exception
): FavoriteRepository {

    override fun getFavoriteProducts(): Flow<List<Product>> {
        return flowOf(emptyList())
    }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return flowOf(emptyList())
    }

    override suspend fun saveProduct(entity: Product) { throw exception }

    override suspend fun removeProduct(id: Int) { throw exception }
}
