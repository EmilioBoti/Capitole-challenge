package com.embot.capitole.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.embot.capitole.core.navigation.NavTab
import com.embot.capitole.core.presentation.components.BottomNavigation
import com.embot.capitole.core.presentation.layout.BaseScreen
import com.embot.capitole.features.favorites.presentation.FavoriteScreen
import com.embot.capitole.features.products.presentation.ProductsScreen
import com.embot.capitole.features.profile.presentation.ProfileScreen

@Composable
fun HomeScreen(currentTab: NavTab = NavTab.PRODUCTS) {
    val currentTab = rememberSaveable { mutableStateOf(currentTab) }

    HomeContent(
        currentTab = currentTab,
        onTabCLicked = { tab -> currentTab.value = tab },
    )

}

@Composable
fun HomeContent(
    currentTab: State<NavTab>,
    onTabCLicked: (NavTab) -> Unit,
) {

    val snackBarHostState = remember { SnackbarHostState() }

    BaseScreen(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        snackBarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        bottomBar = {
            BottomNavigation(
                modifier = Modifier.fillMaxWidth(),
                currentTab = currentTab,
                onItemClicked = onTabCLicked
            )
        }
    ) { paddingValues ->
        when(currentTab.value) {
            NavTab.PRODUCTS -> ProductsScreen(
                paddingValues = paddingValues,
                navigateToFavorite = { onTabCLicked(NavTab.FAVORITES) },
                onShowMessage = { message ->
                    snackBarHostState.showSnackbar(message)
                }
            )
            NavTab.FAVORITES -> FavoriteScreen(
                paddingValues = paddingValues,
                goToProducts = { onTabCLicked(NavTab.PRODUCTS) },
                onShowMessage = { message ->
                    snackBarHostState.showSnackbar(message)
                }
            )
            NavTab.PROFILE -> ProfileScreen(
                paddingValues = paddingValues,
                navigateToFavorite = { onTabCLicked(NavTab.FAVORITES) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    HomeContent(
        currentTab = remember { mutableStateOf(NavTab.PRODUCTS) },
        onTabCLicked = {},
    )
}
