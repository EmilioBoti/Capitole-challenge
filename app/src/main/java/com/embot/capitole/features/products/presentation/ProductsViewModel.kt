package com.embot.capitole.features.products.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.embot.capitole.BuildConfig
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.products.data.mappers.toFavoriteEntity
import com.embot.capitole.features.products.data.repository.ProductsRepository
import com.embot.capitole.features.products.domain.GetProductsWithFavorites
import com.embot.capitole.features.products.presentation.state.ProductsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class ProductsViewModel @Inject constructor(
    getProductsWithFavorites: GetProductsWithFavorites,
    private val repository: ProductsRepository
) : ViewModel() {

    val state: StateFlow<ProductsUiState> = getProductsWithFavorites()
        .map<_, ProductsUiState> { products ->
            ProductsUiState.Success(products)
        }.catch { e ->
            if (BuildConfig.DEBUG) {
                e.printStackTrace()
            }
            this.emit(ProductsUiState.Failure)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ProductsUiState.Loading
        )


    fun onToggleFavorite(product: Product) {
        if (product.isFavorite) {
            removeProduct(product.id)
        } else {
            saveProduct(product = product)
        }
    }

    private fun saveProduct(product: Product) {
        viewModelScope.launch {
            try {
                val entity = product.toFavoriteEntity()
                repository.saveProduct(entity = entity)
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (e: Exception) {
                if (BuildConfig.DEBUG) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun removeProduct(id: Int) {
        viewModelScope.launch {
            try {
                repository.removeProduct(id = id)
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (e: Exception) {
                if (BuildConfig.DEBUG) {
                    e.printStackTrace()
                }
            }
        }
    }

}
