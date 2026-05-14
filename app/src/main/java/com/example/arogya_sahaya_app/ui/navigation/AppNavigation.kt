package com.example.arogya_sahaya_app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.arogya_sahaya_app.ui.screens.*

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Onboarding : Screen("onboarding")
    object ProfileSetup : Screen("profile_setup")
    object Home : Screen("home")
    object Profile : Screen("profile")
    object PillReminder : Screen("pill_reminder")
    object AddMedication : Screen("add_medication")
    object VitalsLog : Screen("vitals_log")
    object HealthCamps : Screen("health_camps")
    object EmergencySos : Screen("emergency_sos")
}

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController)
        }
        composable(Screen.ProfileSetup.route) {
            ProfileSetupScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }
        composable(Screen.PillReminder.route) {
            PillReminderScreen(navController)
        }
        composable(Screen.AddMedication.route) {
            AddMedicationScreen(navController)
        }
        composable(Screen.VitalsLog.route) {
            VitalsLogScreen(navController)
        }
        composable(Screen.HealthCamps.route) {
            HealthCampsScreen(navController)
        }
        composable(Screen.EmergencySos.route) {
            EmergencySosScreen(navController)
        }
    }
}

