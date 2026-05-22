package com.example.jobtrackingapp.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jobtrackingapp.ui.components.StatCard
import com.example.jobtrackingapp.viewmodel.ApplicationViewModel
import com.example.jobtrackingapp.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    jobViewModel: JobViewModel,
    applicationViewModel: ApplicationViewModel
) {
    val totalJobs by jobViewModel.totalJobs.collectAsState(initial = 0)
    val totalInternships by jobViewModel.totalInternships.collectAsState(initial = 0)
    val totalApplicants by applicationViewModel.totalApplicants.collectAsState(initial = 0)
    
    val appliedCount by applicationViewModel.getCountByStatus("Applied").collectAsState(initial = 0)
    val round1Count by applicationViewModel.getCountByStatus("Round1").collectAsState(initial = 0)
    val offeredCount by applicationViewModel.getCountByStatus("Offered").collectAsState(initial = 0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                Text(
                    text = "Overview",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            
            item {
                Row(modifier = Modifier.fillMaxWidth()) {
                    StatCard(
                        title = "Total Jobs",
                        count = totalJobs.toString(),
                        icon = Icons.Default.Work,
                        color = Color(0xFF4CAF50),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    StatCard(
                        title = "Internships",
                        count = totalInternships.toString(),
                        icon = Icons.Default.School,
                        color = Color(0xFFFF9800),
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    StatCard(
                        title = "Applicants",
                        count = totalApplicants.toString(),
                        icon = Icons.Default.People,
                        color = Color(0xFF2196F3),
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    StatCard(
                        title = "Applied",
                        count = appliedCount.toString(),
                        icon = Icons.AutoMirrored.Filled.Assignment,
                        color = Color(0xFF03A9F4),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "Application Status",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        StatusRow(label = "Round 1", count = round1Count, total = totalApplicants, color = Color(0xFFFF9800))
                        StatusRow(label = "Offered", count = offeredCount, total = totalApplicants, color = Color(0xFF4CAF50))
                    }
                }
            }
        }
    }
}

@Composable
fun StatusRow(label: String, count: Int, total: Int, color: Color) {
    val progress = if (total > 0) count.toFloat() / total else 0f
    
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 14.sp)
            Text(text = "$count", fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = color,
            trackColor = color.copy(alpha = 0.2f),
            strokeCap = StrokeCap.Round
        )
    }
}
