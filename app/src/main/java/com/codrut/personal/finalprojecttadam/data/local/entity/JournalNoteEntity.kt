package com.codrut.personal.finalprojecttadam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.remote.JournalNoteDto

@Entity(tableName = "journal_note")
data class JournalNoteEntity(
    @PrimaryKey val id: String,
    val timestampMs: Long,
    val body: String,
    val audioPath: String?,
    val color: String,
)

fun JournalNoteEntity.toDomain() = JournalNote(
    id = id, timestampMs = timestampMs, body = body, audioPath = audioPath,
    color = runCatching { ColorToken.valueOf(color) }.getOrDefault(ColorToken.Peach),
)

fun JournalNote.toEntity() = JournalNoteEntity(id = id, timestampMs = timestampMs, body = body, audioPath = audioPath, color = color.name)
fun JournalNoteDto.toEntity() = JournalNoteEntity(id = id, timestampMs = timestampMs, body = body, audioPath = audioPath, color = color)
