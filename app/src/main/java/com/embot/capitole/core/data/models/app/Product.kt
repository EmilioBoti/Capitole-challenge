package com.embot.capitole.core.data.models.app

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String = "",
    val category: String,
    val image: String? = null,
    val isFavorite: Boolean = false,
    val rate: Double = 0.0,
    val count: Int = 0
)
