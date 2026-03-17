package com.example.nutritiontracker.ui.screens

import com.example.nutritiontracker.domain.model.ingredients.Ingredient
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
import androidx.navigation.NavHostController
import com.example.nutritiontracker.ui.navigation.ingredients.IngredientExpandableFabMenu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IngredientsScreen(navController: NavHostController) {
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
            IngredientExpandableFabMenu(
                onScanBarcode = { navController.navigate("ingredient_scanner") },
                onManualLookup = { navController.navigate("ingredient_lookup") },
                onManualEntry = { navController.navigate("ingredient_entry") }
            )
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
            barcode = "00000000001",
            product_name = "Chicken Breast",
            product_category = "Protein",
            product_brand = "Generic"
        ),
        Ingredient(
            barcode = "00000000002",
            product_name = "Brown Rice",
            product_category = "Grain",
            product_brand = "Generic"
        ),
        Ingredient(
            barcode = "00000000003",
            product_name = "Broccoli",
            product_category = "Vegetable",
            product_brand = "Generic"
        ),
        Ingredient(
            barcode = "00000000004",
            product_name = "Olive Oil",
            product_category = "Fat",
            product_brand = "Generic"
        )
    )
}