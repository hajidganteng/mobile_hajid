package com.example.project_mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.project_mobile.ui.history.HistoryScreen
import com.example.project_mobile.ui.home.HomeScreen
import com.example.project_mobile.ui.pickup.PickupScreen
import com.example.project_mobile.ui.profile.ProfileScreen
import com.example.project_mobile.ui.status.StatusScreen

@Composable
fun JibonNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen(
                onNavigateToPickup = { navController.navigate(BottomNavItem.Pickup.route) },
                onNavigateToStatus = { navController.navigate(BottomNavItem.Status.route) },
                onNavigateToHistory = { navController.navigate(BottomNavItem.History.route) }
            )
        }
        composable(BottomNavItem.Pickup.route) {
            PickupScreen()
        }
        composable(BottomNavItem.Status.route) {
            StatusScreen()
        }
        composable(BottomNavItem.History.route) {
            HistoryScreen()
        }
        composable(BottomNavItem.Profile.route) {
            ProfileScreen()
        }
    }
}
