package com.twoday.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_logs")
data class FoodLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val rawText: String,
    val calories: Int,
    val protein: Int, // grams
    val carbs: Int,   // grams
    val fat: Int,     // grams
    val timestamp: Long = System.currentTimeMillis()
)
