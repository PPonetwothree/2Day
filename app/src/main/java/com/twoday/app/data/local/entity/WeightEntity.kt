package com.twoday.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weights")
data class WeightEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val weight: Float, // in kg
    val timestamp: Long = System.currentTimeMillis()
)
