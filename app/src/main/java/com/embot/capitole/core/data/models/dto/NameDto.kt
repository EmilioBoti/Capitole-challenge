package com.embot.capitole.core.data.models.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NameDto(
    @SerialName("firstname")
    val firstname: String = "",
    @SerialName("lastname")
    val lastname: String = ""
)
