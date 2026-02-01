package com.twoday.app.domain.usecase

import com.twoday.app.domain.model.Mood
import com.twoday.app.domain.repository.MoodRepository

class LogMoodUseCase(
    private val moodRepository: MoodRepository
) {
    suspend operator fun invoke(mood: Mood): Long {
        return moodRepository.logMood(mood)
    }
}

class GetTodayMoodUseCase(
    private val moodRepository: MoodRepository
) {
    operator fun invoke() = moodRepository.getTodayMood()
}

class GetRecentMoodsUseCase(
    private val moodRepository: MoodRepository
) {
    operator fun invoke(limit: Int = 7) = moodRepository.getRecentMoods(limit)
}
