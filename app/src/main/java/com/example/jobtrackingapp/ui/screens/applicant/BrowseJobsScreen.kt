package com.example.jobtrackingapp.ui.screens.applicant

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.jobtrackingapp.ui.components.JobCard
import com.example.jobtrackingapp.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseJobsScreen(
    onJobClick: (Long) -> Unit,
    onApplyClick: (Long) -> Unit,
    viewModel: JobViewModel
) {
    val jobs by viewModel.allJobs.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredJobs = remember(jobs, searchQuery) {
        jobs.filter { 
            it.title.contains(searchQuery, ignoreCase = true) || 
            it.department.contains(searchQuery, ignoreCase = true) ||
            it.location.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search jobs...") },
                        modifier = Modifier.fillMaxWidth().padding(end = 16.dp),
                        shape = RoundedCornerShape(24.dp),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent
                        )
                    )
                }
            )
        }
    ) { padding ->
        if (filteredJobs.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(text = if (searchQuery.isEmpty()) "No jobs available" else "No matching jobs found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 16.dp)
                    .fillMaxSize()
            ) {
                items(filteredJobs) { job ->
                    JobCard(
                        job = job,
                        onClick = { onJobClick(job.id) },
                        onApplyClick = { onApplyClick(job.id) },
                        showApplyButton = true
                    )
                }
            }
        }
    }
}
