package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.FoodLogEntity
import kotlinx.coroutines.flow.Flow

data class DailyFoodSummary(
    val totalCalories: Int,
    val totalProtein: Int,
    val totalCarbs: Int,
    val totalFat: Int
)

@Dao
interface FoodDao {
    
    @Query("SELECT * FROM food_logs ORDER BY timestamp DESC")
    fun getAllFoodLogs(): Flow<List<FoodLogEntity>>
    
    @Query("SELECT * FROM food_logs WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    fun getFoodLogsInRange(startTime: Long, endTime: Long): Flow<List<FoodLogEntity>>
    
    @Query("""
        SELECT 
            COALESCE(SUM(calories), 0) as totalCalories,
            COALESCE(SUM(protein), 0) as totalProtein,
            COALESCE(SUM(carbs), 0) as totalCarbs,
            COALESCE(SUM(fat), 0) as totalFat
        FROM food_logs 
        WHERE timestamp >= :startTime AND timestamp < :endTime
    """)
    fun getDailySummary(startTime: Long, endTime: Long): Flow<DailyFoodSummary>
    
    @Query("SELECT AVG(dailyCalories) FROM (SELECT SUM(calories) as dailyCalories FROM food_logs WHERE timestamp >= :startTime AND timestamp < :endTime GROUP BY date(timestamp / 1000, 'unixepoch'))")
    suspend fun getAverageCaloriesInRange(startTime: Long, endTime: Long): Float?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(foodLog: FoodLogEntity): Long
    
    @Update
    suspend fun update(foodLog: FoodLogEntity)
    
    @Delete
    suspend fun delete(foodLog: FoodLogEntity)
    
    @Query("DELETE FROM food_logs WHERE id = :id")
    suspend fun deleteById(id: Long)
}
