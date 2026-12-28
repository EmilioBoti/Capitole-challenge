package com.embot.capitole.core.data.models.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RatingDto(
    @SerialName("rate") val rate: Double = 0.0,
    @SerialName("count") val count: Int = 0
)
