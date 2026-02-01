package com.twoday.app.domain.usecase

import com.twoday.app.core.utils.DateUtils
import com.twoday.app.domain.model.WeeklySummary
import com.twoday.app.domain.repository.FoodRepository
import com.twoday.app.domain.repository.MoodRepository
import com.twoday.app.domain.repository.TaskRepository
import com.twoday.app.domain.repository.WorkoutRepository

class GetWeeklySummaryUseCase(
    private val taskRepository: TaskRepository,
    private val moodRepository: MoodRepository,
    private val foodRepository: FoodRepository,
    private val workoutRepository: WorkoutRepository
) {
    suspend operator fun invoke(): WeeklySummary {
        val weekStart = DateUtils.getStartOfWeek()
        val weekEnd = DateUtils.getEndOfWeek()
        
        val tasksCompleted = taskRepository.getCompletedCountInRange(weekStart, weekEnd)
        val averageMood = moodRepository.getAverageMoodInRange(weekStart, weekEnd)
        val workoutCount = workoutRepository.getWorkoutCountInRange(weekStart, weekEnd)
        val averageCalories = foodRepository.getAverageCaloriesInRange(weekStart, weekEnd)
        
        val reflection = generateReflection(tasksCompleted, averageMood, workoutCount, averageCalories)
        
        return WeeklySummary(
            tasksCompleted = tasksCompleted,
            averageMood = averageMood,
            workoutCount = workoutCount,
            averageCalories = averageCalories,
            weekStartDate = weekStart,
            weekEndDate = weekEnd,
            reflection = reflection
        )
    }
    
    private fun generateReflection(
        tasksCompleted: Int,
        averageMood: Float?,
        workoutCount: Int,
        averageCalories: Float?
    ): String {
        val parts = mutableListOf<String>()
        
        // Task reflection
        when {
            tasksCompleted >= 10 -> parts.add("You've been productive this week with $tasksCompleted tasks completed!")
            tasksCompleted >= 5 -> parts.add("Good progress on your tasks.")
            tasksCompleted > 0 -> parts.add("Every completed task counts.")
        }
        
        // Mood reflection
        averageMood?.let { mood ->
            when {
                mood >= 4 -> parts.add("Your mood has been positive overall.")
                mood >= 3 -> parts.add("A balanced week emotionally.")
                mood < 3 -> parts.add("Remember to be gentle with yourself.")
            }
        }
        
        // Workout reflection
        when {
            workoutCount >= 5 -> parts.add("Great consistency with $workoutCount workouts!")
            workoutCount >= 3 -> parts.add("Nice effort staying active.")
            workoutCount > 0 -> parts.add("Every movement helps.")
        }
        
        return if (parts.isEmpty()) {
            "Start tracking to see your weekly insights."
        } else {
            parts.joinToString(" ")
        }
    }
}
