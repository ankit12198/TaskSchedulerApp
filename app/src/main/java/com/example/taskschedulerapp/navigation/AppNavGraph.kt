package com.example.taskschedulerapp.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.taskschedulerapp.ui.HomeScreen
import com.example.taskschedulerapp.ui.ReminderScreen
import com.example.taskschedulerapp.ui.SyncScreen
import com.example.taskschedulerapp.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Reminder : Screen("reminder")
    object Sync : Screen("sync")
}

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val viewModel: MainViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToReminder = { navController.navigate(Screen.Reminder.route) },
                onNavigateToSync = { navController.navigate(Screen.Sync.route) }
            )
        }
        composable(Screen.Reminder.route) {
            ReminderScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Sync.route) {
            SyncScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
