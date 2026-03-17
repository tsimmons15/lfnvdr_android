package com.example.nutritiontracker.data.repository

import com.example.nutritiontracker.data.api.ApiResult
import com.example.nutritiontracker.data.api.CHOMPService
import com.example.nutritiontracker.data.api.OpenFoodFactService
import com.example.nutritiontracker.data.api.SafeNetworkCall
import com.example.nutritiontracker.domain.model.ingredients.Ingredient
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class IngredientRepository(
    private val chomp: CHOMPService,
    private val off: OpenFoodFactService
) {

    private val cache = mutableMapOf<String, Ingredient>()

    private val rateLimiter = RateLimiter<String>(3000)

    suspend fun lookupBarcode(barcode: String): ApiResult<Ingredient> {

        cache[barcode]?.let {
            return ApiResult.Success(it)
        }

        if (!rateLimiter.shouldFetch(barcode)) {
            return ApiResult.UnknownError(
                Exception("Rate limited")
            )
        }

        val result = SafeNetworkCall.safeRetrofitApiCall {
            off.getIngredient(barcode)
        }

        if (result is ApiResult.Success) {
            cache[barcode] = result.data
        }

        return result
    }
}
