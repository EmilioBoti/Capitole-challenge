package com.embot.capitole.features.products.data.repository

import com.embot.capitole.core.data.models.app.Product

interface ProductsRepository {

    suspend fun getProducts(): List<Product>

}
