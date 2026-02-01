package com.twoday.app.core.ai

import com.twoday.app.domain.model.FoodMacros

/**
 * Coordinates food parsing: tries rule-based first, falls back to AI estimation.
 * This ensures the app works fully offline while providing good estimates.
 */
class FoodParsingService(
    private val ruleParser: FoodRuleParser = FoodRuleParser(),
    private val aiFallback: FoodAiFallback = FoodAiFallback()
) {
    
    /**
     * Parse food text and return estimated macros.
     * Always returns a result - never fails.
     */
    suspend fun parse(text: String): FoodMacros {
        if (text.isBlank()) {
            return FoodMacros.EMPTY
        }
        
        // Try rule-based parsing first (fast, reliable)
        val ruleResult = ruleParser.parse(text)
        
        if (ruleResult != null) {
            return ruleResult
        }
        
        // Fall back to AI estimation
        return aiFallback.estimate(text)
    }
    
    /**
     * Check if the text likely contains food items.
     */
    fun looksLikeFood(text: String): Boolean {
        val foodKeywords = listOf(
            "ate", "had", "eat", "eating", "breakfast", "lunch", "dinner",
            "snack", "meal", "food", "drink", "drank"
        )
        
        val normalizedText = text.lowercase()
        
        // Check for food keywords
        if (foodKeywords.any { normalizedText.contains(it) }) {
            return true
        }
        
        // Try parsing - if we get a result, it's probably food
        return ruleParser.parse(text) != null
    }
}
