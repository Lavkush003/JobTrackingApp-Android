package com.example.jobtrackingapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.jobtrackingapp.navigation.Screen
import com.example.jobtrackingapp.ui.screens.admin.*
import com.example.jobtrackingapp.ui.screens.applicant.*
import com.example.jobtrackingapp.viewmodel.ApplicationViewModel
import com.example.jobtrackingapp.viewmodel.AuthViewModel
import com.example.jobtrackingapp.viewmodel.JobViewModel

@Composable
fun MainScreen(
    role: String,
    userId: Long,
    authViewModel: AuthViewModel,
    jobViewModel: JobViewModel,
    applicationViewModel: ApplicationViewModel,
    sessionManager: com.example.jobtrackingapp.util.SessionManager,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()
    
    val items = if (role == "ADMIN") {
        listOf(
            BottomNavItem("Dashboard", Screen.AdminDashboard.route, Icons.Default.Dashboard),
            BottomNavItem("Jobs", Screen.AdminJobs.route, Icons.Default.Work),
            BottomNavItem("Applicants", Screen.AdminApplicants.route, Icons.Default.People),
            BottomNavItem("Profile", Screen.Profile.route, Icons.Default.Person)
        )
    } else {
        listOf(
            BottomNavItem("Browse", Screen.ApplicantBrowse.route, Icons.Default.Search),
            BottomNavItem("Applications", Screen.MyApplications.route, Icons.AutoMirrored.Filled.Assignment),
            BottomNavItem("Profile", Screen.Profile.route, Icons.Default.Person)
        )
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            if (item.route == "logout") {
                                authViewModel.logout()
                                onLogout()
                            } else {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = if (role == "ADMIN") Screen.AdminDashboard.route else Screen.ApplicantBrowse.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Admin Routes
            composable(Screen.AdminDashboard.route) {
                AdminDashboardScreen(jobViewModel, applicationViewModel)
            }
            composable(Screen.AdminJobs.route) {
                AdminJobsScreen(
                    onAddJob = { navController.navigate(Screen.AddJob.route) },
                    onJobClick = { /* View details? */ },
                    viewModel = jobViewModel
                )
            }
            composable(Screen.AddJob.route) {
                AddJobScreen(onBack = { navController.popBackStack() }, adminId = userId, viewModel = jobViewModel)
            }
            composable(Screen.AdminApplicants.route) {
                ApplicantsScreen(
                    onApplicantClick = { id -> navController.navigate(Screen.ApplicantDetail.createRoute(id)) },
                    viewModel = applicationViewModel
                )
            }
            composable(Screen.ApplicantDetail.route) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toLongOrNull() ?: 0L
                ApplicantDetailScreen(applicantId = id, onBack = { navController.popBackStack() }, viewModel = applicationViewModel)
            }

            // Applicant Routes
            composable(Screen.ApplicantBrowse.route) {
                BrowseJobsScreen(
                    onJobClick = { id -> navController.navigate(Screen.JobDetail.createRoute(id)) },
                    onApplyClick = { id -> navController.navigate(Screen.ApplicationForm.createRoute(id)) },
                    viewModel = jobViewModel
                )
            }
            composable(Screen.JobDetail.route) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toLongOrNull() ?: 0L
                JobDetailScreen(
                    jobId = id,
                    onBack = { navController.popBackStack() },
                    onApply = { jobId -> navController.navigate(Screen.ApplicationForm.createRoute(jobId)) },
                    viewModel = jobViewModel
                )
            }
            composable(Screen.ApplicationForm.route) { backStackEntry ->
                val jobId = backStackEntry.arguments?.getString("jobId")?.toLongOrNull() ?: 0L
                ApplicationFormScreen(
                    jobId = jobId,
                    userId = userId,
                    onBack = { navController.popBackStack() },
                    onSuccess = { navController.popBackStack() },
                    viewModel = applicationViewModel
                )
            }
            composable(Screen.MyApplications.route) {
                MyApplicationsScreen(userId = userId, viewModel = applicationViewModel)
            }
            composable(Screen.Profile.route) {
                com.example.jobtrackingapp.ui.screens.common.ProfileScreen(
                    sessionManager = sessionManager,
                    onLogout = {
                        authViewModel.logout()
                        onLogout()
                    }
                )
            }
        }
    }
}

data class BottomNavItem(val label: String, val route: String, val icon: ImageVector)
