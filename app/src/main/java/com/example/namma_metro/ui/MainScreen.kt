package com.example.namma_metro.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.namma_metro.data.Station

sealed class Screen(val title: String) {
    object Route : Screen("Route")
    object VisualGuide : Screen("Visual Guide")
    object ExitFinder : Screen("Exit Finder")
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Route) }
    var selectedPath by remember { mutableStateOf<List<Station>>(emptyList()) }

    Scaffold(
        bottomBar = {
            if (currentScreen != Screen.VisualGuide) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Route, contentDescription = null) },
                        label = { Text("Route") },
                        selected = currentScreen == Screen.Route,
                        onClick = { currentScreen = Screen.Route }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                        label = { Text("Exits") },
                        selected = currentScreen == Screen.ExitFinder,
                        onClick = { currentScreen = Screen.ExitFinder }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                is Screen.Route -> RouteScreen { path ->
                    selectedPath = path
                    currentScreen = Screen.VisualGuide
                }
                is Screen.VisualGuide -> VisualGuideScreen(selectedPath) {
                    currentScreen = Screen.Route
                }
                is Screen.ExitFinder -> ExitFinderScreen()
            }
        }
    }
}
