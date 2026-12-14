package com.example.project_mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.project_mobile.ui.benefits.ManfaatJelantahScreen
import com.example.project_mobile.ui.calculator.CalculatorJelantahScreen
import com.example.project_mobile.ui.camera.CameraQrScreen
import com.example.project_mobile.ui.droppoint.DropPointScreen
import com.example.project_mobile.ui.faq.FaqHelpScreen
import com.example.project_mobile.ui.history.HistoryScreen
import com.example.project_mobile.ui.home.HomeScreen
import com.example.project_mobile.ui.pickup.PickupDetailScreen
import com.example.project_mobile.ui.pickup.PickupListScreen
import com.example.project_mobile.ui.pickup.PickupScreen
import com.example.project_mobile.ui.profile.ProfileScreen
import com.example.project_mobile.ui.reminder.ReminderScreen
import com.example.project_mobile.ui.rewards.RewardsStoreScreen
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
                onNavigateToHistory = { navController.navigate(BottomNavItem.History.route) },
                onNavigateToReminder = { navController.navigate("reminder") },
                onNavigateToCameraQr = { navController.navigate("camera_qr") },
                onNavigateToBenefits = { navController.navigate("manfaat_jelantah") },
                onNavigateToRewards = { navController.navigate("rewards") },
                onNavigateToDropPoint = { navController.navigate("droppoint") },
                onNavigateToCalculator = { navController.navigate("calculator") },
                onNavigateToFaq = { navController.navigate("faq") }
            )
        }
        composable(BottomNavItem.Pickup.route) {
            PickupScreen(
                onPickupSubmitted = { nama, alamat, volume, tanggal ->
                    navController.navigate("pickup_detail/$nama/$alamat/$volume/$tanggal")
                },
                onNavigateToList = {
                    navController.navigate("pickup_list")
                }
            )
        }
        composable(
            route = "pickup_detail/{nama}/{alamat}/{volume}/{tanggal}",
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("alamat") { type = NavType.StringType },
                navArgument("volume") { type = NavType.StringType },
                navArgument("tanggal") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nama = backStackEntry.arguments?.getString("nama") ?: "Hajid"
            val alamat = backStackEntry.arguments?.getString("alamat") ?: "Jl. Merdeka No. 45, Jakarta"
            val volume = backStackEntry.arguments?.getString("volume") ?: "10"
            val tanggal = backStackEntry.arguments?.getString("tanggal") ?: "15 Oktober 2026"

            PickupDetailScreen(
                nama = nama,
                alamat = alamat,
                volume = volume,
                tanggal = tanggal,
                onNavigateToStatus = { navController.navigate(BottomNavItem.Status.route) },
                onNavigateToList = { navController.navigate("pickup_list") },
                onNavigateToHome = {
                    navController.navigate(BottomNavItem.Home.route) {
                        popUpTo(BottomNavItem.Home.route) { inclusive = true }
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("pickup_list") {
            PickupListScreen(
                onNavigateToNewPickup = { navController.navigate(BottomNavItem.Pickup.route) },
                onNavigateToDetail = { item ->
                    navController.navigate("pickup_detail/Hajid/${item.address.replace('/', '-')}/${item.volume.replace(" Liter", "")}/${item.date}")
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(BottomNavItem.Status.route) {
            StatusScreen()
        }
        composable(BottomNavItem.History.route) {
            HistoryScreen()
        }
        composable(BottomNavItem.Profile.route) {
            ProfileScreen(
                onNavigateToReminder = { navController.navigate("reminder") },
                onNavigateToCameraQr = { navController.navigate("camera_qr") },
                onNavigateToBenefits = { navController.navigate("manfaat_jelantah") },
                onNavigateToRewards = { navController.navigate("rewards") },
                onNavigateToDropPoint = { navController.navigate("droppoint") },
                onNavigateToCalculator = { navController.navigate("calculator") },
                onNavigateToFaq = { navController.navigate("faq") }
            )
        }
        composable("reminder") {
            ReminderScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("camera_qr") {
            CameraQrScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("manfaat_jelantah") {
            ManfaatJelantahScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("rewards") {
            RewardsStoreScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("droppoint") {
            DropPointScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("calculator") {
            CalculatorJelantahScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("faq") {
            FaqHelpScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
