package com.codrut.personal.finalprojecttadam.data.repository.http

import com.codrut.personal.finalprojecttadam.data.local.dao.JournalNoteDao
import com.codrut.personal.finalprojecttadam.data.local.entity.toDomain
import com.codrut.personal.finalprojecttadam.data.local.entity.toEntity
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.remote.CreateNoteRequest
import com.codrut.personal.finalprojecttadam.data.remote.TadamApiService
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HttpJournalRepository(
    private val api: TadamApiService,
    private val dao: JournalNoteDao,
) : JournalRepository {
    override fun getNotes(): Flow<List<JournalNote>> = channelFlow {
        launch {
            dao.getAll().map { entities -> entities.map { it.toDomain() } }.collect { send(it) }
        }
        runCatching {
            val remote = api.getJournalNotes()
            dao.deleteAll()
            dao.upsertAll(remote.map { it.toEntity() })
        }
    }

    override suspend fun saveNote(note: JournalNote) {
        dao.upsert(note.toEntity())
        runCatching {
            val saved = api.createJournalNote(CreateNoteRequest(body = note.body, color = note.color.name))
            if (saved.id != note.id) {
                dao.delete(note.id)
                dao.upsert(saved.toEntity())
            }
        }
    }

    override suspend fun deleteNote(id: String) {
        dao.delete(id)
        runCatching { api.deleteJournalNote(id) }
    }
}
