package com.embot.capitole.features.products.data.repository

import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.remote.RemoteDataSource
import com.embot.capitole.features.products.data.mappers.toProduct
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ProductsRepositoryImpl @Inject constructor(
    private val dispatcher: DispatcherProvider,
    private val remoteDataSource: RemoteDataSource
) : ProductsRepository {

    override suspend fun getProducts(): List<Product> {
        return withContext(dispatcher.io) {
            remoteDataSource.fetchProducts()
                .getOrThrow()
                .map { it.toProduct() }
        }
    }

}
