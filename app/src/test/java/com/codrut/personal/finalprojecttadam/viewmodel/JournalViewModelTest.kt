package com.codrut.personal.finalprojecttadam.viewmodel

import app.cash.turbine.test
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import com.codrut.personal.finalprojecttadam.ui.viewmodel.JournalViewModel
import com.codrut.personal.finalprojecttadam.util.MainDispatcherRule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class JournalViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `notes are empty when repository has no notes`() = runTest {
        val vm = JournalViewModel(FakeJournalRepository())

        vm.notes.test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `notes are exposed from repository`() = runTest {
        val note = JournalNote("1", 1000L, "Hello world", color = ColorToken.Peach)
        val vm = JournalViewModel(FakeJournalRepository(listOf(note)))

        vm.notes.test {
            val items = awaitItem()
            assertEquals(1, items.size)
            assertEquals("Hello world", items[0].body)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `notes update when repository emits new data`() = runTest {
        val repo = FakeJournalRepository()
        val vm = JournalViewModel(repo)

        vm.notes.test {
            assertTrue(awaitItem().isEmpty())

            repo.saveNote(JournalNote("1", 1000L, "First note", color = ColorToken.Mint))
            assertEquals(1, awaitItem().size)

            repo.saveNote(JournalNote("2", 2000L, "Second note", color = ColorToken.Rose))
            assertEquals(2, awaitItem().size)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `notes are ordered newest first`() = runTest {
        val notes = listOf(
            JournalNote("1", 1000L, "Older", color = ColorToken.Peach),
            JournalNote("2", 3000L, "Newest", color = ColorToken.Mint),
            JournalNote("3", 2000L, "Middle", color = ColorToken.Rose),
        )
        val repo = FakeJournalRepository(notes)
        val vm = JournalViewModel(repo)

        vm.notes.test {
            val items = awaitItem()
            assertEquals("Newest", items[0].body)
            assertEquals("Middle", items[1].body)
            assertEquals("Older", items[2].body)
            cancelAndIgnoreRemainingEvents()
        }
    }
}

// ── Fake ─────────────────────────────────────────────────────────────────────

private class FakeJournalRepository(notes: List<JournalNote> = emptyList()) : JournalRepository {
    private val _notes = MutableStateFlow(notes.sortedByDescending { it.timestampMs })

    override fun getNotes(): Flow<List<JournalNote>> = _notes.asStateFlow()

    override suspend fun saveNote(note: JournalNote) {
        _notes.update { (listOf(note) + it).sortedByDescending { n -> n.timestampMs } }
    }

    override suspend fun deleteNote(id: String) {
        _notes.update { it.filter { n -> n.id != id } }
    }
}
