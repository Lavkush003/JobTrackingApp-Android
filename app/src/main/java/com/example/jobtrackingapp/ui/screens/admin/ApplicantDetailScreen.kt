package com.example.jobtrackingapp.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jobtrackingapp.ui.components.StatusBadge
import com.example.jobtrackingapp.viewmodel.ApplicationViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicantDetailScreen(
    applicantId: Long,
    onBack: () -> Unit,
    viewModel: ApplicationViewModel
) {
    val applicant by viewModel.selectedApplication.collectAsState()
    val history by viewModel.getHistory(applicantId).collectAsState(initial = emptyList())

    LaunchedEffect(applicantId) {
        viewModel.getApplicationById(applicantId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Applicant Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        applicant?.let { app ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = app.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                Text(text = app.email, color = Color.Gray)
                                Text(text = app.phone, color = Color.Gray)
                            }
                            StatusBadge(status = app.status)
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row {
                            Button(
                                onClick = { /* Intent to call */ },
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Call")
                            }
                            OutlinedButton(
                                onClick = { /* Intent to email */ },
                                modifier = Modifier.weight(1f).padding(start = 8.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Email, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Email")
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                DetailSection(title = "Education", content = app.education)
                DetailSection(title = "Experience", content = app.experience)
                DetailSection(title = "Skills", content = app.skills)
                DetailSection(title = "Cover Letter", content = app.coverLetter)
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(text = "Update Status", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                
                var showDialog by remember { mutableStateOf(false) }
                var nextStatus by remember { mutableStateOf("") }
                
                val statuses = listOf("Applied", "Round1", "Round2", "HR", "Offered", "Rejected")
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    statuses.chunked(3).forEach { row ->
                        Column(modifier = Modifier.weight(1f)) {
                            row.forEach { status ->
                                AssistChip(
                                    onClick = {
                                        nextStatus = status
                                        showDialog = true
                                    },
                                    label = { Text(status) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
                
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text("Update Status to $nextStatus?") },
                        text = { Text("Are you sure you want to change the status of this application?") },
                        confirmButton = {
                            TextButton(onClick = {
                                viewModel.updateStatus(app.id, nextStatus, "Status updated by admin")
                                showDialog = false
                            }) {
                                Text("Confirm")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun DetailSection(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(text = title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text(text = content, modifier = Modifier.padding(top = 4.dp))
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp), thickness = 0.5.dp)
    }
}
