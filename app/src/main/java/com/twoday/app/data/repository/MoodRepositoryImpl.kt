package com.twoday.app.data.repository

import com.twoday.app.core.utils.DateUtils
import com.twoday.app.data.local.dao.MoodDao
import com.twoday.app.data.local.entity.MoodEntity
import com.twoday.app.domain.model.Mood
import com.twoday.app.domain.model.MoodScore
import com.twoday.app.domain.repository.MoodRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MoodRepositoryImpl(
    private val moodDao: MoodDao
) : MoodRepository {
    
    override fun getAllMoods(): Flow<List<Mood>> {
        return moodDao.getAllMoods().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getTodayMood(): Flow<Mood?> {
        val startOfDay = DateUtils.getStartOfDay()
        return moodDao.getTodayMood(startOfDay).map { it?.toDomain() }
    }
    
    override fun getRecentMoods(limit: Int): Flow<List<Mood>> {
        return moodDao.getRecentMoods(limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getAverageMoodInRange(startTime: Long, endTime: Long): Float? {
        return moodDao.getAverageMoodInRange(startTime, endTime)
    }
    
    override suspend fun logMood(mood: Mood): Long {
        return moodDao.insert(mood.toEntity())
    }
    
    override suspend fun updateMood(mood: Mood) {
        moodDao.update(mood.toEntity())
    }
    
    override suspend fun deleteMood(mood: Mood) {
        moodDao.delete(mood.toEntity())
    }
    
    private fun MoodEntity.toDomain(): Mood = Mood(
        id = id,
        score = MoodScore.fromValue(moodScore),
        note = note,
        timestamp = timestamp
    )
    
    private fun Mood.toEntity(): MoodEntity = MoodEntity(
        id = id,
        moodScore = score.value,
        note = note,
        timestamp = timestamp
    )
}
