package com.twoday.app.domain.repository

import com.twoday.app.domain.model.Workout
import kotlinx.coroutines.flow.Flow

interface WorkoutRepository {
    fun getAllWorkouts(): Flow<List<Workout>>
    fun getRecentWorkouts(limit: Int = 10): Flow<List<Workout>>
    suspend fun getWorkoutCountInRange(startTime: Long, endTime: Long): Int
    suspend fun logWorkout(workout: Workout): Long
    suspend fun updateWorkout(workout: Workout)
    suspend fun deleteWorkout(workout: Workout)
}
