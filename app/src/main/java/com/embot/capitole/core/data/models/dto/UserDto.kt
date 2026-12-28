package com.embot.capitole.core.data.models.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: NameDto,
    @SerialName("email") val email: String,
    @SerialName("username") val username: String,
    @SerialName("phone") val phone: String = "",
    @SerialName("address") val address: AddressDto? = null,
    @SerialName("__v") val v: Int = 0
)
