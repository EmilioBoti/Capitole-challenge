package com.embot.capitole.features.products.data.repository

import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.core.data.local.LocalDatasource
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.entity.FavoriteEntity
import com.embot.capitole.core.data.remote.RemoteDataSource
import com.embot.capitole.features.products.data.mappers.toProduct
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ProductsRepositoryImpl @Inject constructor(
    private val dispatcher: DispatcherProvider,
    private val localDatasource: LocalDatasource,
    private val remoteDataSource: RemoteDataSource
) : ProductsRepository {

    override suspend fun getProducts(): List<Product> {
        return withContext(dispatcher.io) {
            remoteDataSource.fetchProducts()
                .getOrThrow()
                .map { it.toProduct() }
        }
    }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return localDatasource.fetchFavoriteIds()
            .catch {
                this.emit(emptyList())
            }
    }

    override suspend fun saveProduct(entity: FavoriteEntity) {
        withContext(dispatcher.io) {
            localDatasource.addToFavorite(entity)
                .getOrThrow()
        }
    }

    override suspend fun removeProduct(id: Int) {
        withContext(dispatcher.io) {
            localDatasource.removeFromFavorite(id)
                .getOrThrow()
        }
    }

}
