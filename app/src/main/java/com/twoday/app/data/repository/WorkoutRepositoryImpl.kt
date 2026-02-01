package com.twoday.app.data.repository

import com.twoday.app.data.local.dao.WorkoutDao
import com.twoday.app.data.local.entity.WorkoutEntity
import com.twoday.app.domain.model.Workout
import com.twoday.app.domain.model.WorkoutType
import com.twoday.app.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WorkoutRepositoryImpl(
    private val workoutDao: WorkoutDao
) : WorkoutRepository {
    
    override fun getAllWorkouts(): Flow<List<Workout>> {
        return workoutDao.getAllWorkouts().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getRecentWorkouts(limit: Int): Flow<List<Workout>> {
        return workoutDao.getRecentWorkouts(limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getWorkoutCountInRange(startTime: Long, endTime: Long): Int {
        return workoutDao.getWorkoutCountInRange(startTime, endTime)
    }
    
    override suspend fun logWorkout(workout: Workout): Long {
        return workoutDao.insert(workout.toEntity())
    }
    
    override suspend fun updateWorkout(workout: Workout) {
        workoutDao.update(workout.toEntity())
    }
    
    override suspend fun deleteWorkout(workout: Workout) {
        workoutDao.delete(workout.toEntity())
    }
    
    private fun WorkoutEntity.toDomain(): Workout = Workout(
        id = id,
        type = WorkoutType.fromString(type),
        name = name,
        durationMinutes = durationMinutes,
        sets = sets,
        reps = reps,
        notes = notes,
        timestamp = timestamp
    )
    
    private fun Workout.toEntity(): WorkoutEntity = WorkoutEntity(
        id = id,
        type = type.name,
        name = name,
        durationMinutes = durationMinutes,
        sets = sets,
        reps = reps,
        notes = notes,
        timestamp = timestamp
    )
}
