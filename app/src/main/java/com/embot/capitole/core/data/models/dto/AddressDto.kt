package com.embot.capitole.core.data.models.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddressDto(
    @SerialName("geolocation") val geolocation: GeolocationDto = GeolocationDto(),
    @SerialName("city") val city: String = "",
    @SerialName("street") val street: String = "",
    @SerialName("number") val number: Int = 0,
    @SerialName("zipcode") val zipcode: String = ""
)
