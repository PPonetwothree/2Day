package com.twoday.app.ui.workout

import com.twoday.app.domain.model.Workout
import com.twoday.app.domain.model.WorkoutType

data class WorkoutUiState(
    val selectedType: WorkoutType = WorkoutType.STRENGTH,
    val workoutName: String = "",
    val duration: String = "",
    val sets: String = "",
    val reps: String = "",
    val notes: String = "",
    val recentWorkouts: List<Workout> = emptyList(),
    val weeklyCount: Int = 0,
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val showSuccess: Boolean = false
)
