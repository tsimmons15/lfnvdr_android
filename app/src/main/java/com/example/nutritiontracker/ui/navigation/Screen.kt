package com.example.nutritiontracker.ui.navigation

sealed class Screen(val route: String, val label: String) {
    data object Dashboard : Screen("dashboard", "Dashboard")
    data object Meals : Screen("meals", "Meals")
    data object Ingredients : Screen("ingredients", "Ingredients")
    data object Log : Screen("log", "Log")
    data object Log2 : Screen("log", "Log")
    data object Scanner : Screen("scanner", "Scanner")
}