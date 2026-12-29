package com.embot.capitole.features.products.presentation.state

import com.embot.capitole.core.data.models.app.Product

sealed interface ProductsUiState {
    data object Loading: ProductsUiState
    data class Success(val products: List<Product>): ProductsUiState
    data object Failure: ProductsUiState
}
