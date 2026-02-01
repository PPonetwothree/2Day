package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.DailyIntentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyIntentDao {
    
    @Query("SELECT * FROM daily_intents WHERE date = :date")
    fun getIntentForDate(date: String): Flow<DailyIntentEntity?>
    
    @Query("SELECT * FROM daily_intents ORDER BY createdAt DESC LIMIT :limit")
    fun getRecentIntents(limit: Int = 7): Flow<List<DailyIntentEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(intent: DailyIntentEntity)
    
    @Delete
    suspend fun delete(intent: DailyIntentEntity)
}
