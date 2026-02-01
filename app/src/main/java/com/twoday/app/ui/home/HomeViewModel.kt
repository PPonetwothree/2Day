package com.twoday.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.twoday.app.TwoDayApp
import com.twoday.app.core.utils.DateUtils
import com.twoday.app.domain.model.Mood
import com.twoday.app.domain.model.MoodScore
import com.twoday.app.domain.model.Priority
import com.twoday.app.domain.model.Task
import com.twoday.app.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(
    private val taskRepository: com.twoday.app.domain.repository.TaskRepository,
    private val moodRepository: com.twoday.app.domain.repository.MoodRepository,
    private val foodRepository: com.twoday.app.domain.repository.FoodRepository,
    private val workoutRepository: com.twoday.app.domain.repository.WorkoutRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadInitialData()
        observeData()
    }
    
    private fun loadInitialData() {
        _uiState.update {
            it.copy(
                greeting = DateUtils.getGreeting(),
                dateString = DateUtils.getDisplayDate()
            )
        }
    }
    
    private fun observeData() {
        // Observe tasks
        viewModelScope.launch {
            taskRepository.getTodayTasks().collect { tasks ->
                _uiState.update { 
                    it.copy(
                        tasks = tasks.take(5),
                        isLoading = false
                    ) 
                }
            }
        }
        
        // Observe today's mood
        viewModelScope.launch {
            moodRepository.getTodayMood().collect { mood ->
                _uiState.update { it.copy(todayMood = mood) }
            }
        }
        
        // Observe today's calories
        viewModelScope.launch {
            val startOfDay = DateUtils.getStartOfDay()
            val endOfDay = DateUtils.getEndOfDay()
            foodRepository.getDailySummary(startOfDay, endOfDay).collect { summary ->
                _uiState.update { it.copy(caloriesToday = summary.totalCalories) }
            }
        }
        
        // Observe today's workouts
        viewModelScope.launch {
            val startOfDay = DateUtils.getStartOfDay()
            val endOfDay = DateUtils.getEndOfDay()
            val count = workoutRepository.getWorkoutCountInRange(startOfDay, endOfDay)
            _uiState.update { it.copy(workoutsToday = count) }
        }
    }
    
    fun onDailyIntentChanged(intent: String) {
        _uiState.update { it.copy(dailyIntent = intent) }
    }
    
    fun onTaskCompleted(taskId: Long) {
        viewModelScope.launch {
            taskRepository.completeTask(taskId)
        }
    }
    
    fun onTaskUncompleted(taskId: Long) {
        viewModelScope.launch {
            taskRepository.uncompleteTask(taskId)
        }
    }
    
    fun showMoodDialog() {
        _uiState.update { it.copy(showMoodDialog = true) }
    }
    
    fun hideMoodDialog() {
        _uiState.update { it.copy(showMoodDialog = false) }
    }
    
    fun onMoodSelected(score: MoodScore, note: String? = null) {
        viewModelScope.launch {
            val mood = Mood(score = score, note = note)
            moodRepository.logMood(mood)
            hideMoodDialog()
        }
    }
    
    fun showAddTaskDialog() {
        _uiState.update { it.copy(showAddTaskDialog = true) }
    }
    
    fun hideAddTaskDialog() {
        _uiState.update { it.copy(showAddTaskDialog = false) }
    }
    
    fun onAddTask(title: String, priority: Priority = Priority.NORMAL) {
        if (title.isBlank()) return
        
        viewModelScope.launch {
            val task = Task(title = title, priority = priority)
            taskRepository.addTask(task)
            hideAddTaskDialog()
        }
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = TwoDayApp.instance
                return HomeViewModel(
                    taskRepository = app.taskRepository,
                    moodRepository = app.moodRepository,
                    foodRepository = app.foodRepository,
                    workoutRepository = app.workoutRepository
                ) as T
            }
        }
    }
}
