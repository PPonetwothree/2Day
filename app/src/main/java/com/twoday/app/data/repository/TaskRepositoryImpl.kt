package com.twoday.app.data.repository

import com.twoday.app.core.utils.DateUtils
import com.twoday.app.data.local.dao.TaskDao
import com.twoday.app.data.local.entity.TaskEntity
import com.twoday.app.domain.model.Priority
import com.twoday.app.domain.model.Task
import com.twoday.app.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(
    private val taskDao: TaskDao
) : TaskRepository {
    
    override fun getActiveTasks(): Flow<List<Task>> {
        return taskDao.getActiveTasks().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getTodayTasks(): Flow<List<Task>> {
        val startOfDay = DateUtils.getStartOfDay()
        return taskDao.getTodayTasks(startOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getCompletedTasks(): Flow<List<Task>> {
        return taskDao.getCompletedTasks().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getTaskById(id: Long): Task? {
        return taskDao.getTaskById(id)?.toDomain()
    }
    
    override suspend fun getCompletedCountInRange(startTime: Long, endTime: Long): Int {
        return taskDao.getCompletedCountInRange(startTime, endTime)
    }
    
    override suspend fun addTask(task: Task): Long {
        return taskDao.insert(task.toEntity())
    }
    
    override suspend fun updateTask(task: Task) {
        taskDao.update(task.toEntity())
    }
    
    override suspend fun deleteTask(task: Task) {
        taskDao.delete(task.toEntity())
    }
    
    override suspend fun completeTask(taskId: Long) {
        taskDao.markComplete(taskId)
    }
    
    override suspend fun uncompleteTask(taskId: Long) {
        taskDao.markIncomplete(taskId)
    }
    
    private fun TaskEntity.toDomain(): Task = Task(
        id = id,
        title = title,
        description = description,
        dueDate = dueDate,
        priority = Priority.fromValue(priority),
        completed = completed,
        completedAt = completedAt,
        createdAt = createdAt
    )
    
    private fun Task.toEntity(): TaskEntity = TaskEntity(
        id = id,
        title = title,
        description = description,
        dueDate = dueDate,
        priority = priority.value,
        completed = completed,
        completedAt = completedAt,
        createdAt = createdAt
    )
}
