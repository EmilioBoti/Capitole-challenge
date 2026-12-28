package com.embot.capitole.core.data.models.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    @SerialName("id") val id: Int,
    @SerialName("title") val title: String,
    @SerialName("price") val price: Double,
    @SerialName("description") val description: String = "",
    @SerialName("category") val category: String,
    @SerialName("image") val image: String? = null,
    @SerialName("rating") val rating: RatingDto
)
