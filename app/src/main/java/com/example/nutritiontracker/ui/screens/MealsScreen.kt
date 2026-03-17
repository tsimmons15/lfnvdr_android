package com.example.nutritiontracker.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.nutritiontracker.domain.model.meal.Meal
import com.example.nutritiontracker.ui.meals.MealCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealsScreen(navController: NavHostController) {
    val meals = sampleMeals()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meals") },
                navigationIcon = {
                },
                actions = {
                    IconButton(onClick = { /* search meals */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { /* filter meals */ }) {
                        Icon(Icons.Filled.FilterList, contentDescription = "Filter")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* add meal */ }
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add Meal")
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
            items(meals) { meal ->
                MealCard(meal)
            }
        }
    }
}

fun sampleMeals(): List<Meal> {

    return listOf(

        Meal(
            name = "Breakfast",
            description = "Oatmeal with banana",
            calories = 350,
            time = "7:30 AM",
            icon = Icons.Filled.FreeBreakfast
        ),

        Meal(
            name = "Lunch",
            description = "Chicken salad with avocado",
            calories = 520,
            time = "12:15 PM",
            icon = Icons.Filled.Restaurant
        ),

        Meal(
            name = "Snack",
            description = "Greek yogurt and berries",
            calories = 180,
            time = "3:00 PM",
            icon = Icons.Filled.Fastfood
        ),

        Meal(
            name = "Dinner",
            description = "Grilled salmon with rice",
            calories = 600,
            time = "7:00 PM",
            icon = Icons.Filled.DinnerDining
        )

    )
}