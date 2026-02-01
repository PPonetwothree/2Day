package com.twoday.app.domain.model

data class Workout(
    val id: Long = 0,
    val type: WorkoutType,
    val name: String = "",
    val durationMinutes: Int? = null,
    val sets: Int? = null,
    val reps: Int? = null,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

enum class WorkoutType(val displayName: String, val emoji: String) {
    STRENGTH("Strength", "💪"),
    CARDIO("Cardio", "🏃");
    
    companion object {
        fun fromString(value: String): WorkoutType = 
            entries.find { it.name.equals(value, ignoreCase = true) } ?: STRENGTH
    }
}
