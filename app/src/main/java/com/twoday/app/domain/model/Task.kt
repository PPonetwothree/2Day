package com.twoday.app.domain.model

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val dueDate: Long? = null,
    val priority: Priority = Priority.NORMAL,
    val completed: Boolean = false,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class Priority(val value: Int) {
    NORMAL(0),
    HIGH(1),
    URGENT(2);
    
    companion object {
        fun fromValue(value: Int): Priority = entries.find { it.value == value } ?: NORMAL
    }
}
