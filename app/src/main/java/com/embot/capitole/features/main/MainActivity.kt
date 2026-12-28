package com.embot.capitole.features.main

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.embot.capitole.core.navigation.NavigationGraph
import com.embot.capitole.core.navigation.Screen
import com.embot.capitole.ui.theme.CapitoleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = Color.TRANSPARENT,
                darkScrim = Color.BLACK
            )
        )

        setContent {
            CapitoleTheme(
                darkTheme = false
            ) {
                NavigationGraph(startDestination = Screen.HOME)
            }
        }
    }
}