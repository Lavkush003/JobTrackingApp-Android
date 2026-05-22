package com.example.jobtrackingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jobtrackingapp.data.local.AppDatabase
import com.example.jobtrackingapp.data.repository.AppRepository
import com.example.jobtrackingapp.navigation.Screen
import com.example.jobtrackingapp.ui.screens.MainScreen
import com.example.jobtrackingapp.ui.screens.auth.LoginScreen
import com.example.jobtrackingapp.ui.screens.auth.SignUpScreen
import com.example.jobtrackingapp.ui.screens.splash.SplashScreen
import com.example.jobtrackingapp.ui.theme.JobTrackingAppTheme
import com.example.jobtrackingapp.util.SessionManager
import com.example.jobtrackingapp.viewmodel.ApplicationViewModel
import com.example.jobtrackingapp.viewmodel.AuthViewModel
import com.example.jobtrackingapp.viewmodel.JobViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = AppDatabase.getDatabase(this)
        val repository = AppRepository(
            database.userDao(),
            database.jobDao(),
            database.applicationDao(),
            database.statusHistoryDao()
        )
        val sessionManager = SessionManager(this)

        setContent {
            JobTrackingAppTheme {
                val authViewModel: AuthViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return AuthViewModel(repository, sessionManager) as T
                    }
                })
                val jobViewModel: JobViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return JobViewModel(repository) as T
                    }
                })
                val applicationViewModel: ApplicationViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return ApplicationViewModel(repository) as T
                    }
                })

                JobTrackingApp(authViewModel, jobViewModel, applicationViewModel, sessionManager)
            }
        }
    }
}

@Composable
fun JobTrackingApp(
    authViewModel: AuthViewModel,
    jobViewModel: JobViewModel,
    applicationViewModel: ApplicationViewModel,
    sessionManager: SessionManager
) {
    val navController = rememberNavController()
    val userId by sessionManager.userId.collectAsState(initial = null)
    val userRole by sessionManager.userRole.collectAsState(initial = null)

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToAdmin = {
                    navController.navigate("main/ADMIN") {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToApplicant = {
                    navController.navigate("main/APPLICANT") {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate(Screen.SignUp.route) },
                onLoginSuccess = { role ->
                    navController.navigate("main/$role") {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onSignUpSuccess = { role ->
                    navController.navigate("main/$role") {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable("main/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "APPLICANT"
            MainScreen(
                role = role,
                userId = userId ?: 0L,
                authViewModel = authViewModel,
                jobViewModel = jobViewModel,
                applicationViewModel = applicationViewModel,
                sessionManager = sessionManager,
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
