package com.leftoverchef.app.ui.recipes

// Int.MAX_VALUE znaci da taj filter nije ukljucen
data class RecipeFilters(
    val maxMissingIngredients: Int = Int.MAX_VALUE,
    val maxPrepTime: Int = Int.MAX_VALUE,
    val maxCalories: Int = Int.MAX_VALUE
)
