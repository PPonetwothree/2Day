package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.WorkoutEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    
    @Query("SELECT * FROM workouts ORDER BY timestamp DESC")
    fun getAllWorkouts(): Flow<List<WorkoutEntity>>
    
    @Query("SELECT * FROM workouts WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    fun getWorkoutsInRange(startTime: Long, endTime: Long): Flow<List<WorkoutEntity>>
    
    @Query("SELECT COUNT(*) FROM workouts WHERE timestamp >= :startTime AND timestamp < :endTime")
    suspend fun getWorkoutCountInRange(startTime: Long, endTime: Long): Int
    
    @Query("SELECT * FROM workouts ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentWorkouts(limit: Int = 10): Flow<List<WorkoutEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(workout: WorkoutEntity): Long
    
    @Update
    suspend fun update(workout: WorkoutEntity)
    
    @Delete
    suspend fun delete(workout: WorkoutEntity)
}
