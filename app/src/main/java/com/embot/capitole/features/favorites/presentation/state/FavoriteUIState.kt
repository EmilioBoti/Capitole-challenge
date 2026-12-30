package com.embot.capitole.features.favorites.presentation.state

import com.embot.capitole.core.data.models.app.Product

sealed interface FavoriteUIState {

    data object Loading: FavoriteUIState
    data object Empty: FavoriteUIState
    data object Failure: FavoriteUIState
    data class Success(val data: List<Product>): FavoriteUIState
}
