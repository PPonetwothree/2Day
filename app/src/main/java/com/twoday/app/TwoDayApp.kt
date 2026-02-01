package com.twoday.app

import android.app.Application
import com.twoday.app.core.ai.FoodParsingService
import com.twoday.app.data.local.AppDatabase
import com.twoday.app.data.repository.FoodRepositoryImpl
import com.twoday.app.data.repository.MoodRepositoryImpl
import com.twoday.app.data.repository.TaskRepositoryImpl
import com.twoday.app.data.repository.WorkoutRepositoryImpl
import com.twoday.app.domain.repository.FoodRepository
import com.twoday.app.domain.repository.MoodRepository
import com.twoday.app.domain.repository.TaskRepository
import com.twoday.app.domain.repository.WorkoutRepository

/**
 * Application class for 2day app.
 * Provides simple dependency injection without external libraries.
 */
class TwoDayApp : Application() {
    
    // Database
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    
    // Repositories
    val taskRepository: TaskRepository by lazy { TaskRepositoryImpl(database.taskDao()) }
    val moodRepository: MoodRepository by lazy { MoodRepositoryImpl(database.moodDao()) }
    val foodRepository: FoodRepository by lazy { FoodRepositoryImpl(database.foodDao()) }
    val workoutRepository: WorkoutRepository by lazy { WorkoutRepositoryImpl(database.workoutDao()) }
    
    // Services
    val foodParsingService: FoodParsingService by lazy { FoodParsingService() }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
    
    companion object {
        lateinit var instance: TwoDayApp
            private set
    }
}
