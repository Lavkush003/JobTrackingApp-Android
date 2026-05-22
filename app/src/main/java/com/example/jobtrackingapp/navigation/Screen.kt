package com.example.jobtrackingapp.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    
    // Admin
    object AdminDashboard : Screen("admin_dashboard")
    object AdminJobs : Screen("admin_jobs")
    object AddJob : Screen("add_job")
    object AdminApplicants : Screen("admin_applicants")
    object ApplicantDetail : Screen("applicant_detail/{id}") {
        fun createRoute(id: Long) = "applicant_detail/$id"
    }

    // Applicant
    object ApplicantBrowse : Screen("applicant_browse")
    object JobDetail : Screen("job_detail/{id}") {
        fun createRoute(id: Long) = "job_detail/$id"
    }
    object ApplicationForm : Screen("apply/{jobId}") {
        fun createRoute(jobId: Long) = "apply/$jobId"
    }
    object MyApplications : Screen("my_applications")

    // Common
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}
