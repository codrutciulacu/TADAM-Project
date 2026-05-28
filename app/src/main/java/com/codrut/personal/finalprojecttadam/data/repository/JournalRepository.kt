package com.codrut.personal.finalprojecttadam.data.repository

import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun getNotes(): Flow<List<JournalNote>>
    suspend fun saveNote(note: JournalNote)
    suspend fun deleteNote(id: String)
}
