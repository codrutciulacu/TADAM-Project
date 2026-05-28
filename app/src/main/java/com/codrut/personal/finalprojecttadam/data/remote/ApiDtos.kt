package com.codrut.personal.finalprojecttadam.data.remote

import com.codrut.personal.finalprojecttadam.data.model.*

data class UserDto(val id: String = "user_1", val name: String) {
    fun toDomain() = User(id = id, name = name)
}

data class DayPlanItemDto(val id: String, val time: String, val emoji: String, val title: String, val color: String) {
    fun toDomain() = DayPlanItem(id = id, time = time, emoji = emoji, title = title, color = colorToken())
    private fun colorToken() = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite)
}

data class FamilyMemberDto(val id: String, val name: String, val relation: String, val emoji: String, val phoneNumber: String = "", val color: String) {
    fun toDomain() = FamilyMember(id = id, name = name, relation = relation, emoji = emoji, phoneNumber = phoneNumber, color = colorToken())
    private fun colorToken() = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite)
}

data class AlbumDto(val id: String, val name: String, val emoji: String, val color: String) {
    fun toDomain() = Album(id = id, name = name, emoji = emoji, color = colorToken())
    private fun colorToken() = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.SoftWhite)
}

data class JournalNoteDto(val id: String, val timestampMs: Long, val body: String, val audioPath: String? = null, val color: String) {
    fun toDomain() = JournalNote(id = id, timestampMs = timestampMs, body = body, audioPath = audioPath, color = colorToken())
    private fun colorToken() = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.Peach)
}

data class MoodEntryDto(val id: String, val dateMs: Long, val mood: String) {
    fun toDomain() = MoodEntry(id = id, dateMs = dateMs, mood = runCatching { Mood.valueOf(mood) }.getOrDefault(Mood.Okay))
}

data class CreateNoteRequest(val body: String, val color: String = "Peach")
data class SaveMoodRequest(val mood: String)
data class AddDayPlanItemRequest(val time: String, val emoji: String, val title: String, val color: String = "SoftWhite")
