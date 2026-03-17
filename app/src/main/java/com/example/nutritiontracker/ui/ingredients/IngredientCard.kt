package com.example.nutritiontracker.ui.ingredients

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.nutritiontracker.domain.model.ingredients.Ingredient

@Composable
fun IngredientCard(ingredient: Ingredient) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Filled.DinnerDining,
                contentDescription = ingredient.product_name,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = ingredient.product_name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = ingredient.product_category,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "spacer spacer",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}