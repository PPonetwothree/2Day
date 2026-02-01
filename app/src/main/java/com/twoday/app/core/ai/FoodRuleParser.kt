package com.twoday.app.core.ai

import com.twoday.app.domain.model.FoodMacros

/**
 * Rule-based food parser that uses a local dictionary of common foods.
 * This is the primary parsing method - fast, offline, and reliable.
 */
class FoodRuleParser {
    
    // Dictionary of common foods with approximate macros per serving
    // Format: name -> FoodMacros(calories, protein(g), carbs(g), fat(g))
    private val foodDatabase = mapOf(
        // Indian Foods
        "roti" to FoodMacros(120, 4, 24, 3),
        "chapati" to FoodMacros(120, 4, 24, 3),
        "naan" to FoodMacros(260, 9, 45, 5),
        "paratha" to FoodMacros(260, 6, 32, 12),
        "rice" to FoodMacros(200, 4, 45, 1),
        "dal" to FoodMacros(150, 9, 20, 4),
        "rajma" to FoodMacros(170, 9, 23, 5),
        "chole" to FoodMacros(180, 8, 25, 6),
        "paneer" to FoodMacros(260, 18, 6, 20),
        "curd" to FoodMacros(80, 4, 6, 3),
        "dahi" to FoodMacros(80, 4, 6, 3),
        "yogurt" to FoodMacros(80, 4, 6, 3),
        "lassi" to FoodMacros(150, 5, 20, 5),
        "idli" to FoodMacros(60, 2, 12, 0),
        "dosa" to FoodMacros(130, 4, 22, 3),
        "upma" to FoodMacros(180, 5, 30, 5),
        "poha" to FoodMacros(160, 3, 28, 4),
        "samosa" to FoodMacros(260, 5, 30, 14),
        "biryani" to FoodMacros(400, 15, 50, 15),
        "khichdi" to FoodMacros(250, 8, 40, 6),
        "sabzi" to FoodMacros(100, 3, 12, 5),
        "curry" to FoodMacros(150, 5, 10, 10),
        "raita" to FoodMacros(60, 3, 5, 3),
        "pickle" to FoodMacros(20, 0, 4, 0),
        "papad" to FoodMacros(50, 2, 8, 1),
        
        // Proteins
        "chicken" to FoodMacros(250, 30, 0, 14),
        "egg" to FoodMacros(80, 6, 1, 5),
        "eggs" to FoodMacros(160, 12, 2, 10),
        "fish" to FoodMacros(200, 25, 0, 10),
        "mutton" to FoodMacros(280, 25, 0, 20),
        "lamb" to FoodMacros(280, 25, 0, 20),
        "tofu" to FoodMacros(120, 12, 3, 6),
        "soya" to FoodMacros(150, 15, 10, 7),
        
        // Vegetables
        "salad" to FoodMacros(50, 2, 10, 0),
        "vegetables" to FoodMacros(80, 3, 15, 1),
        "veggies" to FoodMacros(80, 3, 15, 1),
        "potato" to FoodMacros(130, 3, 30, 0),
        "aloo" to FoodMacros(130, 3, 30, 0),
        
        // Fruits
        "apple" to FoodMacros(95, 0, 25, 0),
        "banana" to FoodMacros(105, 1, 27, 0),
        "mango" to FoodMacros(150, 1, 35, 1),
        "orange" to FoodMacros(65, 1, 16, 0),
        "grapes" to FoodMacros(70, 1, 18, 0),
        "papaya" to FoodMacros(60, 1, 15, 0),
        "watermelon" to FoodMacros(50, 1, 12, 0),
        "fruits" to FoodMacros(80, 1, 20, 0),
        
        // Beverages
        "tea" to FoodMacros(30, 0, 5, 1),
        "chai" to FoodMacros(50, 1, 8, 2),
        "coffee" to FoodMacros(5, 0, 1, 0),
        "milk" to FoodMacros(120, 8, 12, 5),
        "juice" to FoodMacros(110, 1, 26, 0),
        "smoothie" to FoodMacros(200, 5, 35, 5),
        "water" to FoodMacros(0, 0, 0, 0),
        
        // Snacks
        "biscuit" to FoodMacros(70, 1, 10, 3),
        "biscuits" to FoodMacros(140, 2, 20, 6),
        "cookies" to FoodMacros(150, 2, 20, 7),
        "chips" to FoodMacros(150, 2, 15, 10),
        "nuts" to FoodMacros(180, 5, 6, 16),
        "almonds" to FoodMacros(170, 6, 6, 15),
        "peanuts" to FoodMacros(160, 7, 5, 14),
        "namkeen" to FoodMacros(150, 4, 18, 7),
        "chocolate" to FoodMacros(150, 2, 17, 9),
        
        // Bread & Cereals
        "bread" to FoodMacros(80, 3, 15, 1),
        "toast" to FoodMacros(80, 3, 15, 1),
        "sandwich" to FoodMacros(300, 12, 35, 12),
        "burger" to FoodMacros(450, 20, 40, 22),
        "pizza" to FoodMacros(280, 12, 35, 10),
        "pasta" to FoodMacros(350, 12, 55, 8),
        "noodles" to FoodMacros(320, 10, 50, 10),
        "maggi" to FoodMacros(320, 8, 45, 12),
        "oats" to FoodMacros(150, 5, 27, 3),
        "cereal" to FoodMacros(150, 3, 30, 2),
        "cornflakes" to FoodMacros(130, 2, 28, 0),
        "muesli" to FoodMacros(200, 6, 35, 5),
        
        // Sweets & Desserts
        "sweet" to FoodMacros(150, 2, 25, 6),
        "mithai" to FoodMacros(200, 4, 30, 8),
        "gulab jamun" to FoodMacros(150, 3, 25, 5),
        "ladoo" to FoodMacros(180, 3, 28, 7),
        "barfi" to FoodMacros(170, 4, 25, 6),
        "halwa" to FoodMacros(200, 3, 30, 8),
        "kheer" to FoodMacros(180, 5, 28, 6),
        "ice cream" to FoodMacros(200, 4, 25, 10),
        "cake" to FoodMacros(250, 4, 35, 11),
        "pastry" to FoodMacros(280, 4, 30, 16)
    )
    
    // Number words for quantity parsing
    private val numberWords = mapOf(
        "one" to 1, "a" to 1, "an" to 1,
        "two" to 2, "couple" to 2,
        "three" to 3,
        "four" to 4,
        "five" to 5,
        "six" to 6,
        "half" to 0.5f,
        "quarter" to 0.25f
    )
    
    /**
     * Parse food text and return estimated macros.
     * Returns null if no foods could be identified.
     */
    fun parse(text: String): FoodMacros? {
        val normalizedText = text.lowercase().trim()
        var totalMacros = FoodMacros.EMPTY
        var foundAny = false
        
        // Split by common separators
        val items = normalizedText.split(",", "and", "&", "+", "\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
        
        for (item in items) {
            val (quantity, macros) = parseItem(item)
            if (macros != null) {
                totalMacros = totalMacros + multiplyMacros(macros, quantity)
                foundAny = true
            }
        }
        
        return if (foundAny) totalMacros else null
    }
    
    private fun parseItem(item: String): Pair<Float, FoodMacros?> {
        val words = item.split(" ").filter { it.isNotEmpty() }
        var quantity = 1f
        var foundFood: FoodMacros? = null
        
        // Try to find quantity
        for (word in words) {
            // Check for numeric quantity
            word.toFloatOrNull()?.let {
                quantity = it
            }
            
            // Check for word-based quantity
            numberWords[word]?.let {
                quantity = it.toFloat()
            }
        }
        
        // Try to find food match
        for (word in words) {
            foodDatabase[word]?.let {
                foundFood = it
            }
        }
        
        // If no single word match, try multi-word foods
        if (foundFood == null) {
            for ((food, macros) in foodDatabase) {
                if (item.contains(food)) {
                    foundFood = macros
                    break
                }
            }
        }
        
        return Pair(quantity, foundFood)
    }
    
    private fun multiplyMacros(macros: FoodMacros, quantity: Float): FoodMacros {
        return FoodMacros(
            calories = (macros.calories * quantity).toInt(),
            protein = (macros.protein * quantity).toInt(),
            carbs = (macros.carbs * quantity).toInt(),
            fat = (macros.fat * quantity).toInt()
        )
    }
}
