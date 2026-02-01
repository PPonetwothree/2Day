package com.twoday.app.data.repository

import com.twoday.app.core.utils.DateUtils
import com.twoday.app.data.local.dao.FoodDao
import com.twoday.app.data.local.entity.FoodLogEntity
import com.twoday.app.domain.model.DailyFoodSummary
import com.twoday.app.domain.model.FoodLog
import com.twoday.app.domain.repository.FoodRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FoodRepositoryImpl(
    private val foodDao: FoodDao
) : FoodRepository {
    
    override fun getAllFoodLogs(): Flow<List<FoodLog>> {
        return foodDao.getAllFoodLogs().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getTodayFoodLogs(): Flow<List<FoodLog>> {
        val startOfDay = DateUtils.getStartOfDay()
        val endOfDay = DateUtils.getEndOfDay()
        return foodDao.getFoodLogsInRange(startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getDailySummary(startTime: Long, endTime: Long): Flow<DailyFoodSummary> {
        return foodDao.getDailySummary(startTime, endTime).map { summary ->
            DailyFoodSummary(
                totalCalories = summary.totalCalories,
                totalProtein = summary.totalProtein,
                totalCarbs = summary.totalCarbs,
                totalFat = summary.totalFat
            )
        }
    }
    
    override suspend fun getAverageCaloriesInRange(startTime: Long, endTime: Long): Float? {
        return foodDao.getAverageCaloriesInRange(startTime, endTime)
    }
    
    override suspend fun logFood(foodLog: FoodLog): Long {
        return foodDao.insert(foodLog.toEntity())
    }
    
    override suspend fun updateFoodLog(foodLog: FoodLog) {
        foodDao.update(foodLog.toEntity())
    }
    
    override suspend fun deleteFoodLog(id: Long) {
        foodDao.deleteById(id)
    }
    
    private fun FoodLogEntity.toDomain(): FoodLog = FoodLog(
        id = id,
        rawText = rawText,
        calories = calories,
        protein = protein,
        carbs = carbs,
        fat = fat,
        timestamp = timestamp
    )
    
    private fun FoodLog.toEntity(): FoodLogEntity = FoodLogEntity(
        id = id,
        rawText = rawText,
        calories = calories,
        protein = protein,
        carbs = carbs,
        fat = fat,
        timestamp = timestamp
    )
}
