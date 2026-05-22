package com.example.jobtrackingapp.ui.screens.applicant

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jobtrackingapp.ui.components.ApplicantCard
import com.example.jobtrackingapp.viewmodel.ApplicationViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApplicationsScreen(
    userId: Long,
    viewModel: ApplicationViewModel
) {
    val myApplications by viewModel.getApplicationsByUser(userId).collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Applications", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        if (myApplications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(text = "You haven't applied for any jobs yet")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 16.dp)
                    .fillMaxSize()
            ) {
                items(myApplications) { app ->
                    ApplicantCard(
                        application = app,
                        onClick = { /* View status timeline? */ }
                    )
                }
            }
        }
    }
}
