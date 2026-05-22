package com.example.jobtrackingapp.ui.screens.admin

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
fun ApplicantsScreen(
    onApplicantClick: (Long) -> Unit,
    viewModel: ApplicationViewModel
) {
    val applications by viewModel.allApplications.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Applicants", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        if (applications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(text = "No applicants found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 16.dp)
                    .fillMaxSize()
            ) {
                items(applications) { app ->
                    ApplicantCard(
                        application = app,
                        onClick = { onApplicantClick(app.id) }
                    )
                }
            }
        }
    }
}
