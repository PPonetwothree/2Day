package com.twoday.app.domain.model

data class Mood(
    val id: Long = 0,
    val score: MoodScore,
    val note: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

enum class MoodScore(val value: Int, val emoji: String, val label: String) {
    ROUGH(1, "😔", "Rough"),
    LOW(2, "😕", "Low"),
    OKAY(3, "😐", "Okay"),
    GOOD(4, "🙂", "Good"),
    GREAT(5, "😊", "Great");
    
    companion object {
        fun fromValue(value: Int): MoodScore = entries.find { it.value == value } ?: OKAY
    }
}
