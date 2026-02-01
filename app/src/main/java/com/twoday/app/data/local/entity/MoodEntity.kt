package com.twoday.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "moods")
data class MoodEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val moodScore: Int, // 1 = rough, 2 = low, 3 = okay, 4 = good, 5 = great
    val note: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
