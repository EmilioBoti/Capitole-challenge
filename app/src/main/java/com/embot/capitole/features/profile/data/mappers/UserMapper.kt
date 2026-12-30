package com.embot.capitole.features.profile.data.mappers

import com.embot.capitole.core.data.models.app.Address
import com.embot.capitole.core.data.models.app.UserProfile
import com.embot.capitole.core.data.models.dto.AddressDto
import com.embot.capitole.core.data.models.dto.UserDto


fun UserDto.toUserProfile(): UserProfile {
    return UserProfile(
        id = this.id,
        username = this.username,
        firstname = this.name.firstname,
        lastname = this.name.lastname,
        email = this.email,
        phone = this.phone,
        address = this.address?.toAddress()
    )
}

fun AddressDto.toAddress(): Address {
    return Address(
        city = this.city,
        street = this.street,
        number = this.number,
        zipcode = this.zipcode
    )
}
