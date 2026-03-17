package com.example.nutritiontracker.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.nutritiontracker.domain.model.navigation.Routes
import com.example.nutritiontracker.ui.screens.*
import com.example.nutritiontracker.ui.viewmodel.IngredientViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionTrackerApp() {
    val navController = rememberNavController()
    val ingredientViewModel: IngredientViewModel = hiltViewModel()


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Tracker")
                },
                navigationIcon = {
                    IconButton(onClick = { /* open drawer */ }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                },

                actions = {
                    IconButton(onClick = { /* search */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }

                    IconButton(onClick = { /* settings */ }) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                val currentDestination =
                    navController.currentBackStackEntryAsState().value?.destination

                Routes.bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        label = { Text(screen.label) },
                        selected = currentDestination?.route == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id)
                                launchSingleTop = true
                            }
                        },
                        icon = {}
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.Dashboard.route) { DashboardScreen(navController) }
            composable(Routes.Meals.route) { MealsScreen(navController) }
            composable(Routes.Ingredients.route) { IngredientsScreen(navController) }
            composable(Routes.Log.route) { LogScreen(navController) }
            composable(Routes.IngredientScanner.route) {
                ScannerScreen(
                    navController,
                    ingredientViewModel::onBarcodeDetected, { navController.popBackStack() })
            }
            composable(Routes.IngredientLookup.route) { IngredientLookupScreen(navController) }
            composable(Routes.IngredientEntry.route) { IngredientEntryScreen(navController) }
        }
    }
}