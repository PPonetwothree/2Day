package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.WeightEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {
    
    @Query("SELECT * FROM weights ORDER BY timestamp DESC")
    fun getAllWeights(): Flow<List<WeightEntity>>
    
    @Query("SELECT * FROM weights ORDER BY timestamp DESC LIMIT 1")
    fun getLatestWeight(): Flow<WeightEntity?>
    
    @Query("SELECT * FROM weights WHERE timestamp >= :startTime AND timestamp < :endTime ORDER BY timestamp DESC")
    fun getWeightsInRange(startTime: Long, endTime: Long): Flow<List<WeightEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(weight: WeightEntity): Long
    
    @Update
    suspend fun update(weight: WeightEntity)
    
    @Delete
    suspend fun delete(weight: WeightEntity)
}
