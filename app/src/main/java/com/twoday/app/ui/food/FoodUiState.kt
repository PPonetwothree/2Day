package com.twoday.app.ui.food

import com.twoday.app.domain.model.FoodLog

data class FoodUiState(
    val inputText: String = "",
    val todayLogs: List<FoodLog> = emptyList(),
    val totalCalories: Int = 0,
    val totalProtein: Int = 0,
    val totalCarbs: Int = 0,
    val totalFat: Int = 0,
    val previewCalories: Int? = null,
    val previewProtein: Int? = null,
    val previewCarbs: Int? = null,
    val previewFat: Int? = null,
    val isProcessing: Boolean = false,
    val isLoading: Boolean = true,
    val showSuccess: Boolean = false
)
