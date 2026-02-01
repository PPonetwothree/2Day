package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.MoodEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    
    @Query("SELECT * FROM moods ORDER BY timestamp DESC")
    fun getAllMoods(): Flow<List<MoodEntity>>
    
    @Query("SELECT * FROM moods WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    fun getMoodsInRange(startTime: Long, endTime: Long): Flow<List<MoodEntity>>
    
    @Query("SELECT * FROM moods WHERE timestamp >= :startOfDay ORDER BY timestamp DESC LIMIT 1")
    fun getTodayMood(startOfDay: Long): Flow<MoodEntity?>
    
    @Query("SELECT AVG(moodScore) FROM moods WHERE timestamp >= :startTime AND timestamp < :endTime")
    suspend fun getAverageMoodInRange(startTime: Long, endTime: Long): Float?
    
    @Query("SELECT * FROM moods ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentMoods(limit: Int = 7): Flow<List<MoodEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(mood: MoodEntity): Long
    
    @Update
    suspend fun update(mood: MoodEntity)
    
    @Delete
    suspend fun delete(mood: MoodEntity)
}
