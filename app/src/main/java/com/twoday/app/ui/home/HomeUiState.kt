package com.twoday.app.ui.home

import com.twoday.app.domain.model.Mood
import com.twoday.app.domain.model.Task

data class HomeUiState(
    val greeting: String = "",
    val dateString: String = "",
    val dailyIntent: String = "",
    val tasks: List<Task> = emptyList(),
    val todayMood: Mood? = null,
    val caloriesToday: Int = 0,
    val workoutsToday: Int = 0,
    val isLoading: Boolean = true,
    val showMoodDialog: Boolean = false,
    val showAddTaskDialog: Boolean = false
)
