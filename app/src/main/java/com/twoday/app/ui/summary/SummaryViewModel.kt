package com.twoday.app.ui.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.twoday.app.TwoDayApp
import com.twoday.app.domain.repository.FoodRepository
import com.twoday.app.domain.repository.MoodRepository
import com.twoday.app.domain.repository.TaskRepository
import com.twoday.app.domain.repository.WorkoutRepository
import com.twoday.app.domain.usecase.GetWeeklySummaryUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SummaryViewModel(
    private val moodRepository: MoodRepository,
    private val getWeeklySummaryUseCase: GetWeeklySummaryUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SummaryUiState())
    val uiState: StateFlow<SummaryUiState> = _uiState.asStateFlow()
    
    init {
        loadSummary()
        observeMoods()
    }
    
    private fun loadSummary() {
        viewModelScope.launch {
            val summary = getWeeklySummaryUseCase()
            _uiState.update {
                it.copy(
                    weeklySummary = summary,
                    isLoading = false
                )
            }
        }
    }
    
    private fun observeMoods() {
        viewModelScope.launch {
            moodRepository.getRecentMoods(7).collect { moods ->
                _uiState.update { it.copy(recentMoods = moods) }
            }
        }
    }
    
    fun refresh() {
        _uiState.update { it.copy(isLoading = true) }
        loadSummary()
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = TwoDayApp.instance
                return SummaryViewModel(
                    moodRepository = app.moodRepository,
                    getWeeklySummaryUseCase = GetWeeklySummaryUseCase(
                        taskRepository = app.taskRepository,
                        moodRepository = app.moodRepository,
                        foodRepository = app.foodRepository,
                        workoutRepository = app.workoutRepository
                    )
                ) as T
            }
        }
    }
}
