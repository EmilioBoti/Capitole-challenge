package com.embot.capitole.core.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.ebot.ui.navigation.NavigationBar
import com.ebot.ui.navigation.NavigationDefaults
import com.ebot.ui.navigation.NavigationItem
import com.embot.capitole.R
import com.embot.capitole.core.navigation.NavTab
import com.embot.capitole.ui.theme.CapitoleTheme

private val navigationTab = listOf(
    NavTab.PRODUCTS,
    NavTab.FAVORITES,
    NavTab.PROFILE,
)

@Composable
fun BottomNavigation(
    modifier: Modifier = Modifier,
    currentTab: State<NavTab>,
    onItemClicked: (NavTab) -> Unit
) {
    NavigationBar(
        modifier = modifier,
        colors = NavigationDefaults.colors(
            container = MaterialTheme.colorScheme.onSurface,
            indicatorColor = MaterialTheme.colorScheme.surface
        ),
        animationDuration = 400
    ) {
        navigationTab.forEach { tab ->
            NavigationItem(
                index = tab.ordinal,
                isSelected = currentTab.value == tab,
                onItemClicked = { onItemClicked(tab) },
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        tint = if (currentTab.value == tab) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.surface
                    )
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavigationPreview() {
    CapitoleTheme {
        BottomNavigation(
            modifier = Modifier.fillMaxWidth(),
            currentTab = remember { mutableStateOf(NavTab.PRODUCTS) },
            onItemClicked = {}
        )
    }
}
