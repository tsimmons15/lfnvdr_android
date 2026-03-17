package com.example.nutritiontracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nutritiontracker.domain.model.navigation.Routes
import com.example.nutritiontracker.ui.screens.IngredientEntryScreen
import com.example.nutritiontracker.ui.screens.IngredientLookupScreen
import com.example.nutritiontracker.ui.screens.IngredientsScreen
import com.example.nutritiontracker.ui.screens.ScannerScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Ingredients.route
    ) {

        composable(Routes.Ingredients.route) {
            IngredientsScreen(navController)
        }

        composable(Routes.IngredientScanner.route) {
            ScannerScreen(navController, {}, {})
        }

        composable(Routes.IngredientLookup.route) {
            IngredientLookupScreen(navController)
        }

        composable(Routes.IngredientEntry.route) {
            IngredientEntryScreen(navController)
        }
    }
}