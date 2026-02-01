package com.twoday.app.core.ai

import com.twoday.app.domain.model.FoodMacros

/**
 * AI fallback for food parsing when rule-based parser fails.
 * In MVP, this provides reasonable estimates based on text analysis.
 * Can be extended to use actual AI API later.
 */
class FoodAiFallback {
    
    // Heuristic-based estimation for unknown foods
    suspend fun estimate(text: String): FoodMacros {
        val normalizedText = text.lowercase()
        val wordCount = text.split(" ", ",").filter { it.isNotBlank() }.size
        
        // Base estimates adjusted by context clues
        var calories = 200
        var protein = 8
        var carbs = 25
        var fat = 8
        
        // Adjust based on keywords
        when {
            containsAny(normalizedText, listOf("fried", "deep", "crispy", "oily")) -> {
                calories += 100
                fat += 10
            }
            containsAny(normalizedText, listOf("grilled", "steamed", "boiled", "baked")) -> {
                calories -= 50
                fat -= 3
            }
            containsAny(normalizedText, listOf("cream", "cheese", "butter", "ghee")) -> {
                calories += 80
                fat += 8
            }
            containsAny(normalizedText, listOf("protein", "chicken", "meat", "fish", "egg")) -> {
                protein += 10
            }
            containsAny(normalizedText, listOf("salad", "vegetable", "green", "raw")) -> {
                calories = 80
                carbs = 12
                fat = 2
            }
            containsAny(normalizedText, listOf("sweet", "sugar", "dessert", "mithai")) -> {
                calories += 50
                carbs += 15
            }
            containsAny(normalizedText, listOf("drink", "juice", "beverage", "shake")) -> {
                calories = 120
                carbs = 25
                protein = 2
                fat = 1
            }
        }
        
        // Adjust for meal size indicators
        when {
            containsAny(normalizedText, listOf("large", "big", "heavy", "full")) -> {
                calories = (calories * 1.5).toInt()
                protein = (protein * 1.5).toInt()
                carbs = (carbs * 1.5).toInt()
                fat = (fat * 1.5).toInt()
            }
            containsAny(normalizedText, listOf("small", "little", "half", "light")) -> {
                calories = (calories * 0.6).toInt()
                protein = (protein * 0.6).toInt()
                carbs = (carbs * 0.6).toInt()
                fat = (fat * 0.6).toInt()
            }
        }
        
        // Scale by number of items mentioned
        if (wordCount > 5) {
            val multiplier = 1 + (wordCount - 5) * 0.15f
            calories = (calories * multiplier).toInt()
            protein = (protein * multiplier).toInt()
            carbs = (carbs * multiplier).toInt()
            fat = (fat * multiplier).toInt()
        }
        
        return FoodMacros(
            calories = calories.coerceIn(50, 1500),
            protein = protein.coerceIn(0, 100),
            carbs = carbs.coerceIn(0, 200),
            fat = fat.coerceIn(0, 80)
        )
    }
    
    private fun containsAny(text: String, keywords: List<String>): Boolean {
        return keywords.any { text.contains(it) }
    }
}
