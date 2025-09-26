package com.zatswahm.composeproject

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val items = listOf(
        BottomNavItem("Chats", painterResource(id = R.drawable.ic_chat), "chat"),
        BottomNavItem("Status", painterResource(id = R.drawable.ic_status), "status"),
        BottomNavItem("Calls", painterResource(id = R.drawable.ic_calls), "calls"),
        BottomNavItem("Profile", painterResource(id = R.drawable.ic_profile), "profile")
    )

    val navControllerBottom = rememberNavController()
    val navBackStackEntry by navControllerBottom.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentItem = items.find { it.route == currentRoute }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(currentItem?.label ?: "Home") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                items.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                item.icon,
                                contentDescription = item.label,
                                modifier = Modifier.size(30.dp)
                            )
                        },
                        label = { Text(item.label) },
                        selected = currentRoute == item.route,
                        onClick = {
                            navControllerBottom.navigate(item.route) {
                                popUpTo(navControllerBottom.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                            selectedTextColor = MaterialTheme.colorScheme.onPrimary,
                            indicatorColor = MaterialTheme.colorScheme.secondary,
                            unselectedIconColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f),
                            unselectedTextColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navControllerBottom,
            startDestination = "chat",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("chat") { ChatScreen() }
            composable("status") { StatusScreen() }
            composable("calls") { CallsScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}

data class BottomNavItem(
    val label: String,
    val icon: Painter,
    val route: String
)
