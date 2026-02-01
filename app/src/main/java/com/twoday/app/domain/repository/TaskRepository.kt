package com.twoday.app.domain.repository

import com.twoday.app.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getActiveTasks(): Flow<List<Task>>
    fun getTodayTasks(): Flow<List<Task>>
    fun getCompletedTasks(): Flow<List<Task>>
    suspend fun getTaskById(id: Long): Task?
    suspend fun getCompletedCountInRange(startTime: Long, endTime: Long): Int
    suspend fun addTask(task: Task): Long
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
    suspend fun completeTask(taskId: Long)
    suspend fun uncompleteTask(taskId: Long)
}
