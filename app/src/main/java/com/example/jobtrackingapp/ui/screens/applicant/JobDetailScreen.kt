package com.example.jobtrackingapp.ui.screens.applicant

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jobtrackingapp.util.DateUtils
import com.example.jobtrackingapp.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobDetailScreen(
    jobId: Long,
    onBack: () -> Unit,
    onApply: (Long) -> Unit,
    viewModel: JobViewModel
) {
    val job by viewModel.selectedJob.collectAsState()

    LaunchedEffect(jobId) {
        viewModel.getJobById(jobId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Job Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        bottomBar = {
            job?.let {
                BottomAppBar(containerColor = MaterialTheme.colorScheme.surface) {
                    Button(
                        onClick = { onApply(it.id) },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("APPLY NOW")
                    }
                }
            }
        }
    ) { padding ->
        job?.let { j ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(text = j.title, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = j.department, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = j.location, color = Color.Gray)
                    
                    Spacer(modifier = Modifier.width(24.dp))
                    
                    Icon(Icons.Default.Work, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = j.salary, color = Color.Gray)
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Posted on: ${DateUtils.formatDate(j.postedDate)}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                SectionTitle("Description")
                Text(text = j.description)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                SectionTitle("Requirements")
                Text(text = j.requirements)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                SectionTitle("Skills Needed")
                Text(text = j.skills)
                
                Spacer(modifier = Modifier.height(80.dp)) // Extra space for bottom bar
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}
