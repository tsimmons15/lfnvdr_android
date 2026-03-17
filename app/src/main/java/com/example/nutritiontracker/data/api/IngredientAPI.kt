package com.example.nutritiontracker.data.api

import com.example.nutritiontracker.domain.model.ingredients.Ingredient
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface IngredientAPI<T> {

    @GET("ingredient")
    suspend fun getIngredient(
        @Query("name") name: String
    ): Response<T>
}