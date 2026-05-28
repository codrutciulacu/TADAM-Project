package com.codrut.personal.finalprojecttadam.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codrut.personal.finalprojecttadam.data.local.entity.JournalNoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalNoteDao {
    @Query("SELECT * FROM journal_note ORDER BY timestampMs DESC")
    fun getAll(): Flow<List<JournalNoteEntity>>

    @Upsert
    suspend fun upsert(note: JournalNoteEntity)

    @Upsert
    suspend fun upsertAll(notes: List<JournalNoteEntity>)

    @Query("DELETE FROM journal_note WHERE id = :id")
    suspend fun delete(id: String)

    @Query("DELETE FROM journal_note")
    suspend fun deleteAll()
}
