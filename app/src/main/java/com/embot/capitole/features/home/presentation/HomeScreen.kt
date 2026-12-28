package com.embot.capitole.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.embot.capitole.core.navigation.NavTab
import com.embot.capitole.core.presentation.components.BottomNavigation
import com.embot.capitole.core.presentation.layout.BaseScreen

@Composable
fun HomeScreen(currentTab: NavTab = NavTab.PRODUCTS) {
    val currentTab = remember { mutableStateOf(currentTab) }

    BaseScreen(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        bottomBar = {
            BottomNavigation(
                modifier = Modifier.fillMaxWidth(),
                currentTab = currentTab,
                onItemClicked = { tab ->
                    currentTab.value = tab
                }
            )
        }
    ) { paddingValues ->
        when(currentTab.value) {
            NavTab.PRODUCTS -> {
                Column(
                    modifier = Modifier.fillMaxSize()
                        .padding(paddingValues)
                ) {
                    Text(
                        text = "HOME"
                    )
                }
            }
            NavTab.FAVORITES -> {}
            NavTab.PROFILE -> {}
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    HomeScreen()
}
