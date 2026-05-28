package com.codrut.tadam.store

import com.codrut.tadam.model.*
import java.util.UUID
import java.util.concurrent.CopyOnWriteArrayList

object DataStore {
    val user = User(name = "Maria")

    val dayPlan: MutableList<DayPlanItem> = CopyOnWriteArrayList(
        listOf(
            DayPlanItem("1", "8:00 AM", "🍳", "Breakfast", "Peach"),
            DayPlanItem("2", "9:00 AM", "💊", "Medication", "Sky"),
            DayPlanItem("3", "10:30 AM", "🚶", "Walk", "Mint"),
            DayPlanItem("4", "12:30 PM", "📞", "Family Call", "Rose"),
            DayPlanItem("5", "3:00 PM", "☕", "Tea Time", "Butter"),
        )
    )

    val familyMembers: List<FamilyMember> = listOf(
        FamilyMember("1", "Sarah", "Daughter", "👩", "+40712345678", "Rose"),
        FamilyMember("2", "Michael", "Son", "🧑", "+40723456789", "Lavender"),
        FamilyMember("3", "Emma", "Grandchild", "🧒", "+40734567890", "Peach"),
    )

    val albums: List<Album> = listOf(
        Album("1", "Family", "👨‍👩‍👧", "Rose"),
        Album("2", "Wedding", "💍", "Peach"),
        Album("3", "Pets", "🐶", "Mint"),
        Album("4", "Holidays", "🏖️", "SoftWhite"),
    )

    val journalNotes: MutableList<JournalNote> = CopyOnWriteArrayList(
        listOf(
            JournalNote("1", System.currentTimeMillis() - 3_600_000L, "Today I saw a robin in the garden. The weather was beautiful.", color = "Peach"),
            JournalNote("2", System.currentTimeMillis() - 86_400_000L, "Watched my favorite movie. Lovely memories of the evening.", color = "Mint"),
            JournalNote("3", System.currentTimeMillis() - 2 * 86_400_000L, "Talked to Sarah for an hour. She's doing well.", color = "Rose"),
        )
    )

    // Keyed by userId — for now single user
    var todayMood: MoodEntry? = null

    fun newId(): String = UUID.randomUUID().toString()
}
