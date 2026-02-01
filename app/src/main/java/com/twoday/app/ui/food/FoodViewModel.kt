package com.twoday.app.ui.food

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.twoday.app.TwoDayApp
import com.twoday.app.core.ai.FoodParsingService
import com.twoday.app.core.utils.DateUtils
import com.twoday.app.domain.model.FoodLog
import com.twoday.app.domain.repository.FoodRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FoodViewModel(
    private val foodRepository: FoodRepository,
    private val foodParsingService: FoodParsingService
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(FoodUiState())
    val uiState: StateFlow<FoodUiState> = _uiState.asStateFlow()
    
    private var previewJob: Job? = null
    
    init {
        observeTodayLogs()
    }
    
    private fun observeTodayLogs() {
        viewModelScope.launch {
            foodRepository.getTodayFoodLogs().collect { logs ->
                val totalCalories = logs.sumOf { it.calories }
                val totalProtein = logs.sumOf { it.protein }
                val totalCarbs = logs.sumOf { it.carbs }
                val totalFat = logs.sumOf { it.fat }
                
                _uiState.update {
                    it.copy(
                        todayLogs = logs,
                        totalCalories = totalCalories,
                        totalProtein = totalProtein,
                        totalCarbs = totalCarbs,
                        totalFat = totalFat,
                        isLoading = false
                    )
                }
            }
        }
    }
    
    fun onInputTextChanged(text: String) {
        _uiState.update { it.copy(inputText = text) }
        
        // Debounce preview parsing
        previewJob?.cancel()
        previewJob = viewModelScope.launch {
            delay(500) // Wait for user to stop typing
            if (text.isNotBlank()) {
                val macros = foodParsingService.parse(text)
                _uiState.update {
                    it.copy(
                        previewCalories = macros.calories,
                        previewProtein = macros.protein,
                        previewCarbs = macros.carbs,
                        previewFat = macros.fat
                    )
                }
            } else {
                clearPreview()
            }
        }
    }
    
    fun onSubmitFood() {
        val text = _uiState.value.inputText.trim()
        if (text.isBlank()) return
        
        viewModelScope.launch {
            _uiState.update { it.copy(isProcessing = true) }
            
            val macros = foodParsingService.parse(text)
            val foodLog = FoodLog(
                rawText = text,
                calories = macros.calories,
                protein = macros.protein,
                carbs = macros.carbs,
                fat = macros.fat
            )
            
            foodRepository.logFood(foodLog)
            
            _uiState.update {
                it.copy(
                    inputText = "",
                    previewCalories = null,
                    previewProtein = null,
                    previewCarbs = null,
                    previewFat = null,
                    isProcessing = false,
                    showSuccess = true
                )
            }
            
            // Hide success message after delay
            delay(2000)
            _uiState.update { it.copy(showSuccess = false) }
        }
    }
    
    fun onDeleteLog(log: FoodLog) {
        viewModelScope.launch {
            foodRepository.deleteFoodLog(log.id)
        }
    }
    
    private fun clearPreview() {
        _uiState.update {
            it.copy(
                previewCalories = null,
                previewProtein = null,
                previewCarbs = null,
                previewFat = null
            )
        }
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = TwoDayApp.instance
                return FoodViewModel(
                    foodRepository = app.foodRepository,
                    foodParsingService = app.foodParsingService
                ) as T
            }
        }
    }
}
