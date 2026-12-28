package com.embot.capitole.core.data.remote

import com.embot.capitole.core.data.models.dto.ProductDto
import com.embot.capitole.core.data.models.dto.UserDto
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val apiServices: ApiServices
) {

    suspend fun fetchProducts(): Result<List<ProductDto>> {
        return try {
            val result = apiServices.getProducts()
            Result.success(result)
        } catch (err: Exception) {
            Result.failure(err)
        }
    }

    suspend fun fetchUser(id: String): Result<UserDto> {
        return try {
            val result = apiServices.getUser(id)
            Result.success(result)
        } catch (err: Exception) {
            Result.failure(err)
        }
    }

}