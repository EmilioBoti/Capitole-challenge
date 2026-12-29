package com.embot.capitole.core.fakes

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.entity.FavoriteEntity
import com.embot.capitole.features.products.data.repository.ProductsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class FakeProductsRepository(
    favoritesIds: List<Int>,
    private val products: List<Product>
): ProductsRepository {

    private val ids: MutableStateFlow<List<Int>> = MutableStateFlow(favoritesIds)

    override suspend fun getProducts(): List<Product> {
        return products
    }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return ids
    }

    override suspend fun saveProduct(entity: FavoriteEntity) {
        ids.update { current -> (current + entity.id).distinct() }
    }

    override suspend fun removeProduct(id: Int) {
        ids.update { current -> (current - id).distinct() }
    }
}