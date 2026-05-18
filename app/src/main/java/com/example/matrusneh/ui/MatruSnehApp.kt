package com.example.matrusneh.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.matrusneh.ui.appointment.AppointmentScreen
import com.example.matrusneh.ui.health.HealthAlertScreen
import com.example.matrusneh.ui.home.HomeScreen
import com.example.matrusneh.ui.kick.KickCounterScreen
import com.example.matrusneh.ui.navigation.MatruRoutes
import com.example.matrusneh.ui.profile.ProfileScreen
import com.example.matrusneh.ui.splash.SplashScreen
import com.example.matrusneh.ui.nutrition.NutritionScreen
import com.example.matrusneh.ui.week.WeekTrackerScreen

@Composable
fun MatruSnehApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = MatruRoutes.Splash,
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() },
    ) {
        composable(MatruRoutes.Splash) {
            SplashScreen(
                onFinished = {
                    navController.navigate(MatruRoutes.Home) {
                        popUpTo(MatruRoutes.Splash) { inclusive = true }
                    }
                },
            )
        }
        composable(MatruRoutes.Home) {
            HomeScreen(
                onOpenKick = { navController.navigate(MatruRoutes.KickCounter) },
                onOpenAppointment = { navController.navigate(MatruRoutes.Appointment) },
                onOpenNutrition = { navController.navigate(MatruRoutes.Nutrition) },
                onOpenHealth = { navController.navigate(MatruRoutes.HealthAlert) },
                onOpenWeek = { navController.navigate(MatruRoutes.WeekTracker) },
                onOpenProfile = { navController.navigate(MatruRoutes.Profile) },
            )
        }
        composable(MatruRoutes.KickCounter) {
            KickCounterScreen(onBack = { navController.popBackStack() })
        }
        composable(MatruRoutes.Appointment) {
            AppointmentScreen(onBack = { navController.popBackStack() })
        }
        composable(MatruRoutes.Nutrition) {
            NutritionScreen(onBack = { navController.popBackStack() })
        }
        composable(MatruRoutes.HealthAlert) {
            HealthAlertScreen(onBack = { navController.popBackStack() })
        }
        composable(MatruRoutes.WeekTracker) {
            WeekTrackerScreen(onBack = { navController.popBackStack() })
        }
        composable(MatruRoutes.Profile) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }
    }
}
