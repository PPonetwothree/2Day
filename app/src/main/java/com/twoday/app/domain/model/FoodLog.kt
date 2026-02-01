package com.twoday.app.domain.model

data class FoodLog(
    val id: Long = 0,
    val rawText: String,
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int,
    val timestamp: Long = System.currentTimeMillis()
)

data class FoodMacros(
    val calories: Int,
    val protein: Int,
    val carbs: Int,
    val fat: Int
) {
    companion object {
        val EMPTY = FoodMacros(0, 0, 0, 0)
    }
    
    operator fun plus(other: FoodMacros): FoodMacros = FoodMacros(
        calories = this.calories + other.calories,
        protein = this.protein + other.protein,
        carbs = this.carbs + other.carbs,
        fat = this.fat + other.fat
    )
}

data class DailyFoodSummary(
    val totalCalories: Int,
    val totalProtein: Int,
    val totalCarbs: Int,
    val totalFat: Int,
    val logs: List<FoodLog> = emptyList()
)
