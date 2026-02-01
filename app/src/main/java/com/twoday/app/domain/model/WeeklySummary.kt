package com.twoday.app.domain.model

data class WeeklySummary(
    val tasksCompleted: Int,
    val averageMood: Float?,
    val workoutCount: Int,
    val averageCalories: Float?,
    val weekStartDate: Long,
    val weekEndDate: Long,
    val reflection: String? = null
)
