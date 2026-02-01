package com.twoday.app.domain.repository

import com.twoday.app.domain.model.DailyFoodSummary
import com.twoday.app.domain.model.FoodLog
import kotlinx.coroutines.flow.Flow

interface FoodRepository {
    fun getAllFoodLogs(): Flow<List<FoodLog>>
    fun getTodayFoodLogs(): Flow<List<FoodLog>>
    fun getDailySummary(startTime: Long, endTime: Long): Flow<DailyFoodSummary>
    suspend fun getAverageCaloriesInRange(startTime: Long, endTime: Long): Float?
    suspend fun logFood(foodLog: FoodLog): Long
    suspend fun updateFoodLog(foodLog: FoodLog)
    suspend fun deleteFoodLog(id: Long)
}
