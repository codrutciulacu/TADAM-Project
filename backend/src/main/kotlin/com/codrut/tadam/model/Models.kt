package com.codrut.tadam.model

import kotlinx.serialization.Serializable

@Serializable
data class User(val id: String = "user_1", val name: String)

@Serializable
data class DayPlanItem(
    val id: String,
    val time: String,
    val emoji: String,
    val title: String,
    val color: String,
)

@Serializable
data class FamilyMember(
    val id: String,
    val name: String,
    val relation: String,
    val emoji: String,
    val phoneNumber: String = "",
    val color: String,
)

@Serializable
data class Album(
    val id: String,
    val name: String,
    val emoji: String,
    val color: String,
)

@Serializable
data class JournalNote(
    val id: String,
    val timestampMs: Long,
    val body: String,
    val audioPath: String? = null,
    val color: String,
)

@Serializable
enum class Mood { Good, Okay, Worried, Tired }

@Serializable
data class MoodEntry(
    val id: String,
    val dateMs: Long,
    val mood: Mood,
)

// Request bodies
@Serializable
data class CreateNoteRequest(val body: String, val color: String = "Peach")

@Serializable
data class SaveMoodRequest(val mood: Mood)

@Serializable
data class AddDayPlanItemRequest(
    val time: String,
    val emoji: String,
    val title: String,
    val color: String = "SoftWhite",
)
