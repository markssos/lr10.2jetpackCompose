package com.example.lr102jc.screens.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lr102jc.screens.screens.CoroutinesScreen
import com.example.lr102jc.screens.screens.FlowScreen
import com.example.lr102jc.screens.screens.StateFlowScreen
import com.example.lr102jc.screens.screens.SharedFlowScreen
import com.example.lr102jc.screens.screens.ErrorHandlingScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("coroutines") },
                    icon = { Icon(Icons.Default.PlayArrow, contentDescription = "Корутины") },
                    label = { Text("Корутины") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("flow") },
                    icon = { Icon(Icons.Default.Done, contentDescription = "Flow") },
                    label = { Text("Flow") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("stateflow") },
                    icon = { Icon(Icons.Default.Refresh, contentDescription = "StateFlow") },
                    label = { Text("StateFlow") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("sharedflow") },
                    icon = { Icon(Icons.Default.Share, contentDescription = "SharedFlow") },
                    label = { Text("SharedFlow") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("errors") },
                    icon = { Icon(Icons.Default.Warning, contentDescription = "Ошибки") },
                    label = { Text("Ошибки") }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "coroutines",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("coroutines") { CoroutinesScreen() }
            composable("flow") { FlowScreen() }
            composable("stateflow") { StateFlowScreen() }
            composable("sharedflow") { SharedFlowScreen() }
            composable("errors") { ErrorHandlingScreen() }
        }
    }
}