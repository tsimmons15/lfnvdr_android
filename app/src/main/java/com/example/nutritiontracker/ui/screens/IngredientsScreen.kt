package com.example.nutritiontracker.ui.screens

import com.example.nutritiontracker.ui.ingredients.Ingredient
import com.example.nutritiontracker.ui.ingredients.IngredientCard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IngredientsScreen() {
    val ingredients = sampleIngredients()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ingredients") },
                navigationIcon = {
                },
                actions = {
                    IconButton(onClick = { /* search ingredients */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* filter */ }) {
                        Icon(Icons.Filled.FilterList, contentDescription = "Filter")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* add ingredient */ }
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Ingredient")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ingredients) { ingredient ->
                IngredientCard(ingredient)
            }
        }
    }
}

fun sampleIngredients(): List<Ingredient> {

    return listOf(
        Ingredient(
            name = "Chicken Breast",
            quantity = 2.0,
            unit = "pieces",
            category = "Protein",
            icon = Icons.Filled.Restaurant
        ),
        Ingredient(
            name = "Brown Rice",
            quantity = 1.5,
            unit = "cups",
            category = "Grain",
            icon = Icons.Filled.RiceBowl
        ),
        Ingredient(
            name = "Broccoli",
            quantity = 200.0,
            unit = "g",
            category = "Vegetable",
            icon = Icons.Filled.Eco
        ),
        Ingredient(
            name = "Olive Oil",
            quantity = 2.0,
            unit = "tbsp",
            category = "Fat",
            icon = Icons.Filled.LocalDining
        )
    )
}