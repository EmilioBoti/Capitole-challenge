package com.embot.capitole.features.favorites.data.repository

import com.embot.capitole.core.data.coroutine.DispatcherProvider
import com.embot.capitole.core.data.local.LocalDatasource
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.favorites.data.mappers.toProduct
import com.embot.capitole.features.products.data.mappers.toFavoriteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FavoriteRepositoryImpl @Inject constructor(
    private val dispatcher: DispatcherProvider,
    private val localDatasource: LocalDatasource
) : FavoriteRepository {

    override fun getFavoriteProducts(): Flow<List<Product>> {
        return localDatasource.fetchFavoriteProducts()
            .map { it.map { favorite -> favorite.toProduct() } }
    }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return localDatasource.fetchFavoriteIds()
            .catch {
                this.emit(emptyList())
            }
    }

    override suspend fun saveProduct(entity: Product) {
        withContext(dispatcher.io) {
            localDatasource.addToFavorite(entity.toFavoriteEntity())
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
