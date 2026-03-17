package com.example.nutritiontracker.domain.model.ingredients

import androidx.compose.ui.graphics.vector.ImageVector

data class FabItem(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)