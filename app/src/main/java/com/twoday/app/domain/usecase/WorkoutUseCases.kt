package com.twoday.app.domain.usecase

import com.twoday.app.domain.model.Workout
import com.twoday.app.domain.repository.WorkoutRepository

class LogWorkoutUseCase(
    private val workoutRepository: WorkoutRepository
) {
    suspend operator fun invoke(workout: Workout): Long {
        return workoutRepository.logWorkout(workout)
    }
}

class GetRecentWorkoutsUseCase(
    private val workoutRepository: WorkoutRepository
) {
    operator fun invoke(limit: Int = 10) = workoutRepository.getRecentWorkouts(limit)
}

class DeleteWorkoutUseCase(
    private val workoutRepository: WorkoutRepository
) {
    suspend operator fun invoke(workout: Workout) {
        workoutRepository.deleteWorkout(workout)
    }
}
