package com.twoday.app.ui.summary

import com.twoday.app.domain.model.Mood
import com.twoday.app.domain.model.WeeklySummary

data class SummaryUiState(
    val weeklySummary: WeeklySummary? = null,
    val recentMoods: List<Mood> = emptyList(),
    val isLoading: Boolean = true
)
