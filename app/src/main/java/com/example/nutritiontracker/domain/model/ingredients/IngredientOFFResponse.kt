package com.example.nutritiontracker.domain.model.ingredients

data class OpenFoodFactsResponse(
    val code: String?,
    val status: Int?,
    val status_verbose: String?,
    val product: OpenFoodFactsProduct?
)

fun OpenFoodFactsResponse.toDomain(): Ingredient? {
    val p = product ?: return null

    return Ingredient(
        barcode = code ?: return null,
        product_name = p.product_name.orEmpty(),
        product_brand = p.brands.orEmpty()
    )
}

data class OpenFoodFactsProduct(
    val product_name: String?,
    val brands: String?,
    val quantity: String?,
    val categories: String?,
    val nutriments: OpenFoodFactsNutrition?
)

data class OpenFoodFactsNutrition(
    val energy_kcal_100g: Double?,
    val fat_100g: Double?,
    val carbohydrates_100g: Double?,
    val sugars_100g: Double?,
    val proteins_100g: Double?,
    val salt_100g: Double?,
    val fiber_100g: Double?
)