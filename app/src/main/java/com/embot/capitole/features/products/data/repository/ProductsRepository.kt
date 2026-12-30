package com.embot.capitole.features.products.data.repository

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.core.data.models.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

interface ProductsRepository {

    suspend fun getProducts(): List<Product>
}
