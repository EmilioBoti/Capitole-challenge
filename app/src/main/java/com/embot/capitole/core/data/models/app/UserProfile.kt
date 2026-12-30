package com.embot.capitole.core.data.models.app


data class UserProfile(
    val id: Int,
    val firstname: String,
    val lastname: String,
    val email: String,
    val username: String,
    val phone: String = "",
    val address: Address? = null,
)

data class Address(
    val city: String,
    val street: String,
    val number: Int,
    val zipcode: String
)
