package com.embot.capitole.features.products.presentation.state

sealed interface ProductEvent {
    data class ProductAdded(val productName: String): ProductEvent
    data class ProductRemoved(val productName: String): ProductEvent
    data object Fail: ProductEvent
}
