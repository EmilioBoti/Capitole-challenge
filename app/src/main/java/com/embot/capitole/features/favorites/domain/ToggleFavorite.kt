package com.embot.capitole.features.favorites.domain

import com.embot.capitole.BuildConfig
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

sealed interface ToggleResult {
    data class Added(val productName: String): ToggleResult
    data class Removed(val productName: String): ToggleResult
}

class ToggleFavorite @Inject constructor(
    private val repository: FavoriteRepository
) {

    suspend operator fun invoke(product: Product): Result<ToggleResult> {
        return try {
            val result = if (product.isFavorite) {
                repository.removeProduct(id = product.id)
                ToggleResult.Removed(productName = product.title)
            } else {
                repository.saveProduct(entity = product)
                ToggleResult.Added(productName = product.title)
            }
            Result.success(result)
        } catch (e: CancellationException) {
            throw e
        } catch (exception: Exception) {
            if (BuildConfig.DEBUG) exception.printStackTrace()
            Result.failure(exception)
        }
    }

}
