package com.twoday.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_intents")
data class DailyIntentEntity(
    @PrimaryKey
    val date: String, // Format: "yyyy-MM-dd"
    val intent: String,
    val createdAt: Long = System.currentTimeMillis()
)
