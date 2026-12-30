package com.embot.capitole.core.stubs

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.entity.FavoriteEntity
import com.embot.capitole.features.products.data.repository.ProductsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FailingProductsRepository(
    private val exception: Throwable
): ProductsRepository {

    override suspend fun getProducts(): List<Product> { throw exception }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return flowOf(emptyList())
    }

    override suspend fun saveProduct(entity: FavoriteEntity) { throw exception }

    override suspend fun removeProduct(id: Int) { throw exception }
}