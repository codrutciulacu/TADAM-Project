package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import kotlinx.coroutines.flow.Flow

interface WellnessRepository {
    fun getTodayMood(): Flow<MoodEntry?>
    suspend fun saveMoodEntry(entry: MoodEntry)
}
