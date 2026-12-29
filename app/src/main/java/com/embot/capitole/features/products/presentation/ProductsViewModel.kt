package com.embot.capitole.features.products.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.embot.capitole.BuildConfig
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.products.data.mappers.toFavoriteEntity
import com.embot.capitole.features.products.data.repository.ProductsRepository
import com.embot.capitole.features.products.domain.GetProductsWithFavorites
import com.embot.capitole.features.products.presentation.state.ProductEvent
import com.embot.capitole.features.products.presentation.state.ProductsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ProductsViewModel @Inject constructor(
    getProductsWithFavorites: GetProductsWithFavorites,
    private val repository: ProductsRepository
) : ViewModel() {

    private val _event: MutableSharedFlow<ProductEvent> = MutableSharedFlow()
    val event: SharedFlow<ProductEvent> = _event.asSharedFlow()

    private val retry: MutableStateFlow<Int> = MutableStateFlow(0)

    val state: StateFlow<ProductsUiState> = retry.flatMapLatest { value ->
        getProductsWithFavorites()
            .map<_, ProductsUiState> { products ->
                ProductsUiState.Success(products)
            }.onStart {
                this.emit(ProductsUiState.Loading)
                if (value != 0) delay(500.milliseconds)
            }.catch { e ->
                if (BuildConfig.DEBUG) {
                    e.printStackTrace()
                }
                this.emit(ProductsUiState.Failure)
            }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProductsUiState.Loading
    )


    fun onRetry() { retry.update { it + 1 } }

    fun onToggleFavorite(product: Product) {
        if (product.isFavorite) {
            removeProduct(product = product)
        } else {
            saveProduct(product = product)
        }
    }

    private fun saveProduct(product: Product) {
        viewModelScope.launch {
            try {
                val entity = product.toFavoriteEntity()
                repository.saveProduct(entity = entity)
                _event.emit(ProductEvent.ProductAdded(product.title))
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (e: Exception) {
                if (BuildConfig.DEBUG) { e.printStackTrace() }
                _event.emit(ProductEvent.Fail)
            }
        }
    }

    private fun removeProduct(product: Product) {
        viewModelScope.launch {
            try {
                repository.removeProduct(id = product.id)
                _event.emit(ProductEvent.ProductRemoved(product.title))
            } catch (cancellation: CancellationException) {
                throw cancellation
            } catch (e: Exception) {
                if (BuildConfig.DEBUG) { e.printStackTrace() }
                _event.emit(ProductEvent.Fail)
            }
        }
    }

}
