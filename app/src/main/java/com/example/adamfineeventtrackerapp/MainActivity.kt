package com.example.adamfineeventtrackerapp

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.adamfineeventtrackerapp.data.AppDatabase
import com.example.adamfineeventtrackerapp.data.AuthRepository
import com.example.adamfineeventtrackerapp.data.EventRepository
import com.example.adamfineeventtrackerapp.reminders.ReminderScheduler
import com.example.adamfineeventtrackerapp.ui.events.EventListScreen
import com.example.adamfineeventtrackerapp.ui.events.EventListViewModel
import com.example.adamfineeventtrackerapp.ui.login.LoginView
import com.example.adamfineeventtrackerapp.ui.login.LoginViewModel
import com.example.adamfineeventtrackerapp.ui.settings.SettingsScreen
import com.example.adamfineeventtrackerapp.ui.settings.SettingsViewModel
import com.example.adamfineeventtrackerapp.ui.theme.AdamFineEventTrackerAppTheme

// Sets up the app and the screens
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.create(applicationContext)
        val authRepository = AuthRepository(db.userDao())
        val eventRepository = EventRepository(db.eventDao())
        val reminderScheduler = ReminderScheduler(applicationContext)

        setContent {
            AdamFineEventTrackerAppTheme(darkTheme = true, dynamicColor = false) {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = ROUTE_LOGIN) {
                    composable(ROUTE_LOGIN) {
                        LoginView(
                            viewModel = viewModel(factory = LoginViewModel.factory(authRepository)),
                            onLoginSuccess = { username -> navController.navigate("events/${Uri.encode(username)}") }
                        )
                    }

                    composable(ROUTE_EVENTS) { entry ->
                        val username = entry.arguments?.getString("username").orEmpty()
                        EventListScreen(
                            viewModel = viewModel(factory = EventListViewModel.factory(username, eventRepository, reminderScheduler)),
                            onOpenSettings = { navController.navigate(ROUTE_SETTINGS) }
                        )
                    }

                    composable(ROUTE_SETTINGS) {
                        SettingsScreen(
                            viewModel = viewModel<SettingsViewModel>(),
                            onBack = { navController.popBackStack() },
                            onSignOut = {
                                navController.navigate(ROUTE_LOGIN) {
                                    popUpTo(ROUTE_LOGIN) { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    private companion object {
        const val ROUTE_LOGIN = "login"
        const val ROUTE_EVENTS = "events/{username}"
        const val ROUTE_SETTINGS = "settings"
    }
}
