package com.embot.capitole.core.data.remote

import com.embot.capitole.core.data.models.dto.ProductDto
import com.embot.capitole.core.data.models.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiServices {

    @GET("/products")
    suspend fun getProducts(): List<ProductDto>

    @GET("/users/{id}")
    suspend fun getUser(@Path("id") id: String): UserDto

}