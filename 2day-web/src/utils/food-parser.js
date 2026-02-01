// Food parsing utility - rule-based parser for common food items

const FOOD_DATABASE = {
    // Proteins
    'egg': { calories: 70, protein: 6, carbs: 0, fat: 5 },
    'eggs': { calories: 70, protein: 6, carbs: 0, fat: 5 },
    'chicken breast': { calories: 165, protein: 31, carbs: 0, fat: 3.6 },
    'chicken': { calories: 165, protein: 31, carbs: 0, fat: 3.6 },
    'salmon': { calories: 206, protein: 22, carbs: 0, fat: 13 },
    'tuna': { calories: 132, protein: 28, carbs: 0, fat: 1 },
    'tofu': { calories: 76, protein: 8, carbs: 2, fat: 4.8 },
    'greek yogurt': { calories: 100, protein: 10, carbs: 6, fat: 0.4 },
    'yogurt': { calories: 100, protein: 10, carbs: 6, fat: 0.4 },

    // Carbs
    'rice': { calories: 130, protein: 2.7, carbs: 28, fat: 0.3 },
    'brown rice': { calories: 112, protein: 2.6, carbs: 24, fat: 0.9 },
    'pasta': { calories: 131, protein: 5, carbs: 25, fat: 1.1 },
    'bread': { calories: 79, protein: 2.7, carbs: 15, fat: 1 },
    'oats': { calories: 71, protein: 2.5, carbs: 12, fat: 1.5 },
    'oatmeal': { calories: 71, protein: 2.5, carbs: 12, fat: 1.5 },
    'potato': { calories: 77, protein: 2, carbs: 17, fat: 0.1 },
    'sweet potato': { calories: 86, protein: 1.6, carbs: 20, fat: 0.1 },
    'quinoa': { calories: 120, protein: 4.4, carbs: 21, fat: 1.9 },

    // Fruits
    'banana': { calories: 105, protein: 1.3, carbs: 27, fat: 0.4 },
    'apple': { calories: 95, protein: 0.5, carbs: 25, fat: 0.3 },
    'orange': { calories: 62, protein: 1.2, carbs: 15, fat: 0.2 },
    'berries': { calories: 50, protein: 1, carbs: 12, fat: 0.3 },
    'strawberries': { calories: 50, protein: 1, carbs: 12, fat: 0.3 },
    'blueberries': { calories: 84, protein: 1.1, carbs: 21, fat: 0.5 },
    'avocado': { calories: 160, protein: 2, carbs: 9, fat: 15 },

    // Vegetables
    'broccoli': { calories: 55, protein: 3.7, carbs: 11, fat: 0.6 },
    'spinach': { calories: 23, protein: 2.9, carbs: 3.6, fat: 0.4 },
    'salad': { calories: 20, protein: 1, carbs: 4, fat: 0.2 },
    'carrots': { calories: 41, protein: 0.9, carbs: 10, fat: 0.2 },
    'tomato': { calories: 22, protein: 1.1, carbs: 4.8, fat: 0.2 },

    // Nuts & Seeds
    'almonds': { calories: 164, protein: 6, carbs: 6, fat: 14 },
    'peanut butter': { calories: 188, protein: 8, carbs: 7, fat: 16 },
    'walnuts': { calories: 185, protein: 4.3, carbs: 3.9, fat: 18.5 },

    // Dairy
    'milk': { calories: 103, protein: 8, carbs: 12, fat: 2.4 },
    'cheese': { calories: 113, protein: 7, carbs: 1, fat: 9 },
    'cottage cheese': { calories: 98, protein: 11, carbs: 3.4, fat: 4.3 },

    // Beverages
    'coffee': { calories: 2, protein: 0.3, carbs: 0, fat: 0 },
    'tea': { calories: 2, protein: 0, carbs: 0, fat: 0 },
    'protein shake': { calories: 120, protein: 20, carbs: 3, fat: 2 },
    'smoothie': { calories: 150, protein: 3, carbs: 30, fat: 2 },

    // Common meals
    'pizza slice': { calories: 285, protein: 12, carbs: 36, fat: 10 },
    'burger': { calories: 354, protein: 20, carbs: 33, fat: 16 },
    'sandwich': { calories: 250, protein: 15, carbs: 30, fat: 8 },
};

// Extract quantity from text (e.g., "2 eggs", "1 banana")
function extractQuantity(text) {
    const match = text.match(/^(\d+(?:\.\d+)?)\s+/);
    if (match) {
        return {
            quantity: parseFloat(match[1]),
            remainingText: text.substring(match[0].length).trim()
        };
    }
    return { quantity: 1, remainingText: text };
}

// Parse a single food item
function parseFoodItem(itemText) {
    const { quantity, remainingText } = extractQuantity(itemText.toLowerCase().trim());

    // Try to find exact match
    if (FOOD_DATABASE[remainingText]) {
        const base = FOOD_DATABASE[remainingText];
        return {
            calories: Math.round(base.calories * quantity),
            protein: Math.round(base.protein * quantity),
            carbs: Math.round(base.carbs * quantity),
            fat: Math.round(base.fat * quantity)
        };
    }

    // Try to find partial match
    for (const [key, value] of Object.entries(FOOD_DATABASE)) {
        if (remainingText.includes(key) || key.includes(remainingText)) {
            return {
                calories: Math.round(value.calories * quantity),
                protein: Math.round(value.protein * quantity),
                carbs: Math.round(value.carbs * quantity),
                fat: Math.round(value.fat * quantity)
            };
        }
    }

    return null;
}

// Main parsing function
export function parseFoodText(text) {
    if (!text || text.trim() === '') {
        return null;
    }

    // Split by common delimiters
    const items = text.split(/[,;\n]+/).map(s => s.trim()).filter(s => s);

    if (items.length === 0) {
        return null;
    }

    let totalCalories = 0;
    let totalProtein = 0;
    let totalCarbs = 0;
    let totalFat = 0;
    let parsedCount = 0;

    for (const item of items) {
        const parsed = parseFoodItem(item);
        if (parsed) {
            totalCalories += parsed.calories;
            totalProtein += parsed.protein;
            totalCarbs += parsed.carbs;
            totalFat += parsed.fat;
            parsedCount++;
        }
    }

    // Only return if at least one item was parsed
    if (parsedCount > 0) {
        return {
            calories: totalCalories,
            protein: totalProtein,
            carbs: totalCarbs,
            fat: totalFat
        };
    }

    return null;
}

// Get suggestions based on partial input
export function getFoodSuggestions(text) {
    if (!text || text.length < 2) {
        return [];
    }

    const lowerText = text.toLowerCase();
    return Object.keys(FOOD_DATABASE)
        .filter(key => key.includes(lowerText))
        .slice(0, 5);
}
