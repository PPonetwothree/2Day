package com.twoday.app.domain.repository

import com.twoday.app.domain.model.Mood
import kotlinx.coroutines.flow.Flow

interface MoodRepository {
    fun getAllMoods(): Flow<List<Mood>>
    fun getTodayMood(): Flow<Mood?>
    fun getRecentMoods(limit: Int = 7): Flow<List<Mood>>
    suspend fun getAverageMoodInRange(startTime: Long, endTime: Long): Float?
    suspend fun logMood(mood: Mood): Long
    suspend fun updateMood(mood: Mood)
    suspend fun deleteMood(mood: Mood)
}
