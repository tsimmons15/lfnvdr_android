package com.example.nutritiontracker.ui.ingredients

import androidx.compose.ui.graphics.vector.ImageVector

data class Ingredient(
    val name: String,
    val quantity: Double,
    val unit: String,
    val category: String,
    val icon: ImageVector
)