package com.twoday.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String, // "strength" or "cardio"
    val name: String = "",
    val durationMinutes: Int? = null,
    val sets: Int? = null,
    val reps: Int? = null,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
