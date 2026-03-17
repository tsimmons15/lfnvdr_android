package com.example.nutritiontracker.domain.model.ingredients

data class ChompResponse(
    val barcode: String?,
    val product_name: String?,
    val product_brand: String?,
    val nutrition: ChompNutrition?
)

fun ChompResponse.toDomain(): Ingredient? {
    return Ingredient(
        barcode = barcode ?: return null,
        product_name = product_name.orEmpty(),
        product_brand = product_brand.orEmpty()
    )
}

data class ChompNutrition(
    val calories: Double?,
    val fat: Double?,
    val carbs: Double?,
    val protein: Double?,
    val sugar: Double?,
    val fiber: Double?,
    val sodium: Double?
)