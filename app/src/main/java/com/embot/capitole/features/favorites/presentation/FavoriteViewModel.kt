package com.embot.capitole.features.favorites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.embot.capitole.BuildConfig
import com.embot.capitole.core.data.models.app.Product
import com.embot.capitole.features.favorites.data.repository.FavoriteRepository
import com.embot.capitole.features.favorites.domain.ToggleFavorite
import com.embot.capitole.features.favorites.domain.ToggleResult
import com.embot.capitole.features.favorites.presentation.state.FavoriteUIState
import com.embot.capitole.features.products.presentation.state.ProductEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    repository: FavoriteRepository,
    private val toggleFavorite: ToggleFavorite
): ViewModel() {

    private val _event: MutableSharedFlow<ProductEvent> = MutableSharedFlow()
    val event: SharedFlow<ProductEvent> = _event.asSharedFlow()

    val state: StateFlow<FavoriteUIState> = repository.getFavoriteProducts()
        .map<_, FavoriteUIState> { products ->
            if (products.isEmpty()) {
                FavoriteUIState.Empty
            } else {
                FavoriteUIState.Success(products)
            }
        }
        .catch { e ->
            if (BuildConfig.DEBUG) e.printStackTrace()
            this.emit(FavoriteUIState.Failure)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoriteUIState.Loading
        )


    fun onToggleFavorite(product: Product) {
        viewModelScope.launch {
            toggleFavorite(product = product)
                .onSuccess { result ->
                    val event = when(result) {
                        is ToggleResult.Added -> ProductEvent.ProductAdded(result.productName)
                        is ToggleResult.Removed -> ProductEvent.ProductRemoved(result.productName)
                    }
                    _event.emit(event)
                }
                .onFailure {
                    _event.emit(ProductEvent.Fail)
                }
        }
    }
}
