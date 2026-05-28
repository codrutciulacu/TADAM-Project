package com.codrut.personal.finalprojecttadam.data

import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.local.entity.AlbumEntity
import com.codrut.personal.finalprojecttadam.data.local.entity.DayPlanItemEntity
import com.codrut.personal.finalprojecttadam.data.local.entity.JournalNoteEntity
import com.codrut.personal.finalprojecttadam.data.local.entity.MoodEntryEntity
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.DayPlanItem
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.model.Mood
import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import com.codrut.personal.finalprojecttadam.data.remote.DayPlanItemDto
import com.codrut.personal.finalprojecttadam.data.remote.JournalNoteDto
import com.codrut.personal.finalprojecttadam.data.remote.MoodEntryDto
import org.junit.Assert.assertEquals
import org.junit.Test

class DtoMappingTest {

    // ── ColorToken parsing ────────────────────────────────────────────────────

    @Test
    fun `entity with valid color token maps to correct ColorToken`() {
        val entity = DayPlanItemEntity("1", "8:00 AM", "🍳", "Breakfast", "Peach")
        assertEquals(ColorToken.Peach, entity.toDomain().color)
    }

    @Test
    fun `entity with unknown color token falls back to SoftWhite`() {
        val entity = DayPlanItemEntity("1", "8:00 AM", "🍳", "Breakfast", "UNKNOWN_COLOR")
        assertEquals(ColorToken.SoftWhite, entity.toDomain().color)
    }

    @Test
    fun `entity with empty color string falls back to SoftWhite`() {
        val entity = DayPlanItemEntity("1", "8:00 AM", "🍳", "Breakfast", "")
        assertEquals(ColorToken.SoftWhite, entity.toDomain().color)
    }

    @Test
    fun `journal note entity with unknown color falls back to Peach`() {
        val entity = JournalNoteEntity("1", 1000L, "Note body", null, "NOT_A_COLOR")
        assertEquals(ColorToken.Peach, entity.toDomain().color)
    }

    // ── Mood parsing ──────────────────────────────────────────────────────────

    @Test
    fun `mood entity with valid mood string maps correctly`() {
        val entity = MoodEntryEntity("1", 1000L, "Good")
        assertEquals(Mood.Good, entity.toDomain().mood)
    }

    @Test
    fun `mood entity with unknown mood string falls back to Okay`() {
        val entity = MoodEntryEntity("1", 1000L, "UNKNOWN_MOOD")
        assertEquals(Mood.Okay, entity.toDomain().mood)
    }

    // ── Domain → Entity roundtrip ─────────────────────────────────────────────

    @Test
    fun `DayPlanItem roundtrip through entity preserves all fields`() {
        val original = DayPlanItem("42", "9:00 AM", "💊", "Medication", ColorToken.Sky)
        val roundtripped = original.toEntity().toDomain()
        assertEquals(original, roundtripped)
    }

    @Test
    fun `JournalNote roundtrip through entity preserves all fields`() {
        val original = JournalNote("7", 5000L, "A note", audioPath = null, color = ColorToken.Mint)
        val roundtripped = original.toEntity().toDomain()
        assertEquals(original, roundtripped)
    }

    @Test
    fun `MoodEntry roundtrip through entity preserves all fields`() {
        val original = MoodEntry("3", 9000L, Mood.Tired)
        val roundtripped = original.toEntity().toDomain()
        assertEquals(original, roundtripped)
    }

    // ── DTO → Entity ──────────────────────────────────────────────────────────

    @Test
    fun `DayPlanItemDto toEntity stores color as string name`() {
        val dto = DayPlanItemDto("1", "10:30 AM", "🚶", "Walk", "Mint")
        val entity = dto.toEntity()
        assertEquals("Mint", entity.color)
        assertEquals("Walk", entity.title)
    }

    @Test
    fun `JournalNoteDto toEntity preserves timestamp and body`() {
        val dto = JournalNoteDto("5", 12345L, "Saw a robin today", null, "Rose")
        val entity = dto.toEntity()
        assertEquals(12345L, entity.timestampMs)
        assertEquals("Saw a robin today", entity.body)
        assertEquals("Rose", entity.color)
    }

    @Test
    fun `MoodEntryDto toEntity preserves mood string`() {
        val dto = MoodEntryDto("1", 1000L, "Worried")
        val entity = dto.toEntity()
        assertEquals("Worried", entity.mood)
    }

    // ── Album ─────────────────────────────────────────────────────────────────

    @Test
    fun `all ColorToken values survive entity roundtrip`() {
        ColorToken.entries.forEach { token ->
            val entity = AlbumEntity("id", "Name", "🖼️", token.name)
            assertEquals(token, entity.toDomain().color)
        }
    }
}
