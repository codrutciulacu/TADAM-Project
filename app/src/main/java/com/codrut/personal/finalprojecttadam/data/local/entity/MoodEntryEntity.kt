package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.Mood
import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import com.codrut.personal.finalprojecttadam.data.remote.MoodEntryDto

@Entity(tableName = "mood_entry")
data class MoodEntryEntity(
    @PrimaryKey val id: String,
    val dateMs: Long,
    val mood: String,
)

fun MoodEntryEntity.toDomain() = MoodEntry(
    id = id, dateMs = dateMs,
    mood = runCatching { Mood.valueOf(mood) }.getOrDefault(Mood.Okay),
)

fun MoodEntry.toEntity() = MoodEntryEntity(id = id, dateMs = dateMs, mood = mood.name)
fun MoodEntryDto.toEntity() = MoodEntryEntity(id = id, dateMs = dateMs, mood = mood)
