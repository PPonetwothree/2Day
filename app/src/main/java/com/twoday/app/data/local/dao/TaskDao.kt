package com.twoday.app.data.local.dao

import androidx.room.*
import com.twoday.app.data.local.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    
    @Query("SELECT * FROM tasks WHERE completed = 0 ORDER BY priority DESC, createdAt DESC")
    fun getActiveTasks(): Flow<List<TaskEntity>>
    
    @Query("SELECT * FROM tasks WHERE completed = 0 AND (dueDate IS NULL OR dueDate >= :startOfDay) ORDER BY priority DESC, dueDate ASC")
    fun getTodayTasks(startOfDay: Long): Flow<List<TaskEntity>>
    
    @Query("SELECT * FROM tasks WHERE completed = 1 ORDER BY completedAt DESC LIMIT 50")
    fun getCompletedTasks(): Flow<List<TaskEntity>>
    
    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): TaskEntity?
    
    @Query("SELECT COUNT(*) FROM tasks WHERE completed = 1 AND completedAt >= :startTime AND completedAt < :endTime")
    suspend fun getCompletedCountInRange(startTime: Long, endTime: Long): Int
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: TaskEntity): Long
    
    @Update
    suspend fun update(task: TaskEntity)
    
    @Delete
    suspend fun delete(task: TaskEntity)
    
    @Query("UPDATE tasks SET completed = 1, completedAt = :completedAt WHERE id = :taskId")
    suspend fun markComplete(taskId: Long, completedAt: Long = System.currentTimeMillis())
    
    @Query("UPDATE tasks SET completed = 0, completedAt = NULL WHERE id = :taskId")
    suspend fun markIncomplete(taskId: Long)
    
    // Auto-rollover: Get overdue incomplete tasks
    @Query("SELECT * FROM tasks WHERE completed = 0 AND dueDate IS NOT NULL AND dueDate < :today")
    suspend fun getOverdueTasks(today: Long): List<TaskEntity>
}
