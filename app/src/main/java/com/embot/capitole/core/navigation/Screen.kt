package com.embot.capitole.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen: NavKey {

    @Serializable
    data object HOME: Screen

    @Serializable
    data object Favorites: Screen

    @Serializable
    data object Profile: Screen

}
