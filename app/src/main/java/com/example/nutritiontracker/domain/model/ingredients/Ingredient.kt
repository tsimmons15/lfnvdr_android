package com.example.nutritiontracker.domain.model.ingredients

import androidx.compose.ui.graphics.vector.ImageVector

data class Ingredient(
    val barcode: String,
    val product_name: String,
    val product_brand: String,
    val product_category: String = ""
)