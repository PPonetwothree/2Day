package com.twoday.app.domain.usecase

import com.twoday.app.core.ai.FoodParsingService
import com.twoday.app.domain.model.FoodLog
import com.twoday.app.domain.model.FoodMacros
import com.twoday.app.domain.repository.FoodRepository

class ParseFoodTextUseCase(
    private val foodParsingService: FoodParsingService = FoodParsingService()
) {
    suspend operator fun invoke(text: String): FoodMacros {
        return foodParsingService.parse(text)
    }
}

class LogFoodUseCase(
    private val foodRepository: FoodRepository,
    private val foodParsingService: FoodParsingService = FoodParsingService()
) {
    suspend operator fun invoke(rawText: String): FoodLog {
        val macros = foodParsingService.parse(rawText)
        
        val foodLog = FoodLog(
            rawText = rawText,
            calories = macros.calories,
            protein = macros.protein,
            carbs = macros.carbs,
            fat = macros.fat
        )
        
        val id = foodRepository.logFood(foodLog)
        return foodLog.copy(id = id)
    }
}

class GetTodayFoodLogsUseCase(
    private val foodRepository: FoodRepository
) {
    operator fun invoke() = foodRepository.getTodayFoodLogs()
}

class DeleteFoodLogUseCase(
    private val foodRepository: FoodRepository
) {
    suspend operator fun invoke(id: Long) {
        foodRepository.deleteFoodLog(id)
    }
}
