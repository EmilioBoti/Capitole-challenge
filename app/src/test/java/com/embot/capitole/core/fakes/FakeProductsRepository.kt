package com.embot.capitole.core.fakes

import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.products.data.repository.ProductsRepository

class FakeProductsRepository: ProductsRepository {

    private var products: List<Product> = emptyList()

    fun setProduct(products: List<Product>) {
        this.products = products
    }

    fun clear() {
        this.products = emptyList()
    }


    override suspend fun getProducts(): List<Product> {
        return products
    }
}