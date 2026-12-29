package com.embot.capitole.features.products.domain

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.products.data.repository.ProductsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetProductsWithFavorites @Inject constructor(
    private val repository: ProductsRepository
) {

    operator fun invoke(): Flow<List<Product>> = combine(
        repository.getFavoritesIds(),
        products()
    ) { ids, products ->
        val favoritesIds = ids.toSet()
        products.map { product ->
            product.copy(
                isFavorite = favoritesIds.contains(product.id)
            )
        }
    }

    private fun products() = flow {
        val result = repository.getProducts()
        this.emit(result)
    }

}
