package com.ucb.mapexplorer.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ucb.mapexplorer.community.presentation.screen.CommunityScreen
import com.ucb.mapexplorer.map.presentation.screen.MapScreen
import com.ucb.mapexplorer.profile.presentation.screen.ProfileScreen
import com.ucb.mapexplorer.rewards.presentation.screen.RewardsScreen
import com.ucb.mapexplorer.social.presentation.screen.SocialScreen
import org.jetbrains.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Map

data class BottomNavItem(
    val label: String,
    val route: NavRoute,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    val items = listOf(
        BottomNavItem("Mapa",      NavRoute.Map,       Icons.Default.Map),
        BottomNavItem("Social",    NavRoute.Social,    Icons.Default.Group),
        BottomNavItem("Premios",   NavRoute.Rewards,   Icons.Default.Star),
        BottomNavItem("Comunidad", NavRoute.Community, Icons.Default.Person),
        BottomNavItem("Perfil",    NavRoute.Profile,   Icons.Default.Person),
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute?.contains(item.route::class.simpleName ?: "") == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(item.icon, contentDescription = item.label)
                        },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = NavRoute.Map,
            modifier = Modifier.padding(padding)
        ) {
            composable<NavRoute.Map>       { MapScreen() }
            composable<NavRoute.Social>    { SocialScreen() }
            composable<NavRoute.Rewards>   { RewardsScreen() }
            composable<NavRoute.Community> { CommunityScreen() }
            composable<NavRoute.Profile>   { ProfileScreen() }
        }
    }
}