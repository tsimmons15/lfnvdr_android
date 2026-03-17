package com.example.nutritiontracker.domain.model.meal

import androidx.compose.ui.graphics.vector.ImageVector

data class Meal(
    val name: String,
    val description: String,
    val calories: Int,
    val time: String,
    val icon: ImageVector
)