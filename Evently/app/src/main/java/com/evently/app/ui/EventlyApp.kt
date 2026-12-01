package com.evently.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.evently.app.ui.screens.*
import com.evently.app.ui.theme.*

private data class Tab(val route: String, val label: String, val icon: ImageVector)
private val tabs = listOf(
    Tab("home", "Accueil", Icons.Outlined.Home),
    Tab("events", "Événements", Icons.Outlined.CalendarMonth),
    Tab("reservations", "Réservations", Icons.Outlined.ConfirmationNumber),
    Tab("add", "Ajouter", Icons.Outlined.AddCircleOutline),
)

@Composable
fun EventlyApp() {
    val nav = rememberNavController()
    val current = nav.currentBackStackEntryAsState().value?.destination?.route
    Scaffold(
        containerColor = Bg,
        bottomBar = {
            if (tabs.any { it.route == current }) {
                NavigationBar(containerColor = Color.White) {
                    tabs.forEach { t ->
                        NavigationBarItem(
                            selected = current == t.route,
                            onClick = { nav.navigate(t.route) { popUpTo("home"); launchSingleTop = true } },
                            icon = { Icon(t.icon, null) },
                            label = { Text(t.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Violet, selectedTextColor = Violet, indicatorColor = VioletLight)
                        )
                    }
                }
            }
        }
    ) { pad ->
        NavHost(nav, startDestination = "login", modifier = Modifier.padding(pad)) {
            composable("login") { LoginScreen { nav.navigate("home") { popUpTo("login") { inclusive = true } } } }
            composable("home") { HomeScreen(nav) }
            composable("events") { EventsScreen(nav) }
            composable("reservations") { ReservationsScreen() }
            composable("add") { AddEventScreen(onBack = { nav.popBackStack() }, onDone = { nav.navigate("events") }) }
            composable("details/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) {
                DetailsScreen(it.arguments!!.getInt("id"), onBack = { nav.popBackStack() })
            }
        }
    }
}
