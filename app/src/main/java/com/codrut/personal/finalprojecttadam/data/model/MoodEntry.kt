package com.codrut.personal.finalprojecttadam.data.model

enum class Mood { Good, Okay, Worried, Tired }

data class MoodEntry(
    val id: String,
    val dateMs: Long,
    val mood: Mood,
)
