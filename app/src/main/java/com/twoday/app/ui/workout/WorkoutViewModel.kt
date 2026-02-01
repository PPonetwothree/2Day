package com.twoday.app.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.twoday.app.TwoDayApp
import com.twoday.app.core.utils.DateUtils
import com.twoday.app.domain.model.Workout
import com.twoday.app.domain.model.WorkoutType
import com.twoday.app.domain.repository.WorkoutRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class WorkoutViewModel(
    private val workoutRepository: WorkoutRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(WorkoutUiState())
    val uiState: StateFlow<WorkoutUiState> = _uiState.asStateFlow()
    
    init {
        observeRecentWorkouts()
        loadWeeklyCount()
    }
    
    private fun observeRecentWorkouts() {
        viewModelScope.launch {
            workoutRepository.getRecentWorkouts(10).collect { workouts ->
                _uiState.update { 
                    it.copy(
                        recentWorkouts = workouts,
                        isLoading = false
                    ) 
                }
            }
        }
    }
    
    private fun loadWeeklyCount() {
        viewModelScope.launch {
            val weekStart = DateUtils.getStartOfWeek()
            val weekEnd = DateUtils.getEndOfWeek()
            val count = workoutRepository.getWorkoutCountInRange(weekStart, weekEnd)
            _uiState.update { it.copy(weeklyCount = count) }
        }
    }
    
    fun onTypeSelected(type: WorkoutType) {
        _uiState.update { it.copy(selectedType = type) }
    }
    
    fun onWorkoutNameChanged(name: String) {
        _uiState.update { it.copy(workoutName = name) }
    }
    
    fun onDurationChanged(duration: String) {
        // Only allow numbers
        if (duration.all { it.isDigit() } || duration.isEmpty()) {
            _uiState.update { it.copy(duration = duration) }
        }
    }
    
    fun onSetsChanged(sets: String) {
        if (sets.all { it.isDigit() } || sets.isEmpty()) {
            _uiState.update { it.copy(sets = sets) }
        }
    }
    
    fun onRepsChanged(reps: String) {
        if (reps.all { it.isDigit() } || reps.isEmpty()) {
            _uiState.update { it.copy(reps = reps) }
        }
    }
    
    fun onNotesChanged(notes: String) {
        _uiState.update { it.copy(notes = notes) }
    }
    
    fun onSaveWorkout() {
        val state = _uiState.value
        
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            
            val workout = Workout(
                type = state.selectedType,
                name = state.workoutName.ifBlank { state.selectedType.displayName },
                durationMinutes = state.duration.toIntOrNull(),
                sets = state.sets.toIntOrNull(),
                reps = state.reps.toIntOrNull(),
                notes = state.notes
            )
            
            workoutRepository.logWorkout(workout)
            
            // Reset form
            _uiState.update {
                it.copy(
                    workoutName = "",
                    duration = "",
                    sets = "",
                    reps = "",
                    notes = "",
                    isSaving = false,
                    showSuccess = true
                )
            }
            
            // Refresh weekly count
            loadWeeklyCount()
            
            // Hide success after delay
            delay(2000)
            _uiState.update { it.copy(showSuccess = false) }
        }
    }
    
    fun onDeleteWorkout(workout: Workout) {
        viewModelScope.launch {
            workoutRepository.deleteWorkout(workout)
            loadWeeklyCount()
        }
    }
    
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = TwoDayApp.instance
                return WorkoutViewModel(
                    workoutRepository = app.workoutRepository
                ) as T
            }
        }
    }
}
