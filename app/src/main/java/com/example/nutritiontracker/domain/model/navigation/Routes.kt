package com.example.nutritiontracker.domain.model.navigation

sealed class Routes(val route: String, val label: String = "") {
    /*
     * Main Navigation screens
     */
    data object Dashboard : Routes("dashboard", "Dashboard")
    data object Meals : Routes("meals", "Meals")
    data object Ingredients : Routes("ingredients", "Ingredients")
    data object Log : Routes("log", "Log")

    companion object {
        val bottomNavItems = listOf(
            Dashboard,
            Meals,
            Ingredients,
            Log
        )
    }

    /*
     * Ingredients related routes
     */
    data object IngredientScanner : Routes("ingredient_scanner")
    data object IngredientLookup : Routes("ingredient_lookup")
    data object IngredientEntry : Routes("ingredient_entry")
}