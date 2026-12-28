package com.embot.capitole.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.embot.capitole.features.home.presentation.HomeScreen


@Composable
fun NavigationGraph(startDestination: Screen) {
    val navigation = rememberNavBackStack(startDestination)

    val entries = entryProvider<NavKey> {
        entry<Screen.HOME> {
            HomeScreen(currentTab = NavTab.PRODUCTS)
        }
        entry<Screen.Favorites> {
            HomeScreen(currentTab = NavTab.FAVORITES)
        }
        entry<Screen.Profile> {
            HomeScreen(currentTab = NavTab.PROFILE)
        }
    }

    NavDisplay(
        backStack = navigation,
        entryProvider = entries
    )

}