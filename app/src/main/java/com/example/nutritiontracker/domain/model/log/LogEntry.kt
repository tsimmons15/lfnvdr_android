package com.example.nutritiontracker.domain.model.log

import androidx.compose.ui.graphics.vector.ImageVector

data class LogEntry(
    val title: String,
    val description: String,
    val time: String,
    val icon: ImageVector
)