package com.example.jobtrackingapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusBadge(status: String) {
    val backgroundColor = when (status) {
        "Applied" -> Color(0xFF2196F3)
        "Round1" -> Color(0xFFFF9800)
        "Round2" -> Color(0xFFFF5722)
        "HR" -> Color(0xFF9C27B0)
        "Offered" -> Color(0xFF4CAF50)
        "Rejected" -> Color(0xFFF44336)
        else -> Color.Gray
    }

    Text(
        text = status.uppercase(),
        color = Color.White,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
