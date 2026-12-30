package com.embot.capitole.core.fakes

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class FakeFavoriteRepository: FavoriteRepository {

    private val favorites: MutableStateFlow<List<Product>> = MutableStateFlow(emptyList())
    private val favoritesIds: MutableStateFlow<List<Int>> = MutableStateFlow(emptyList())

    fun setFavorites(items: List<Product>) {
        favorites.update { items }
    }

    fun setFavoritesIds(ids: List<Int>) {
        favoritesIds.update { ids }
    }

    fun clear() {
        favorites.update { emptyList() }
    }

    override fun getFavoriteProducts(): Flow<List<Product>> {
        return favorites
    }

    override fun getFavoritesIds(): Flow<List<Int>> {
        return favoritesIds
    }

    override suspend fun saveProduct(entity: Product) {
        favoritesIds.update { current -> (current + entity.id).distinct() }
        favorites.update { current -> (current + entity).distinct() }
    }

    override suspend fun removeProduct(id: Int) {
        favoritesIds.update { current -> (current - id).distinct() }
        favorites.update { current -> current.filter { it.id != id } }
    }
}