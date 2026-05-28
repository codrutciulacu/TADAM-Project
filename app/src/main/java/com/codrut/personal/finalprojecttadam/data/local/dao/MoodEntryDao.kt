package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.MoodEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodEntryDao {
    @Query("SELECT * FROM mood_entry ORDER BY dateMs DESC LIMIT 1")
    fun getLatest(): Flow<MoodEntryEntity?>

    @Upsert
    suspend fun upsert(entry: MoodEntryEntity)
}
