package com.codrut.personal.finalprojecttadam.viewmodel

import app.cash.turbine.test
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import com.codrut.personal.finalprojecttadam.ui.viewmodel.CaptureUiState
import com.codrut.personal.finalprojecttadam.ui.viewmodel.JournalCaptureViewModel
import com.codrut.personal.finalprojecttadam.util.MainDispatcherRule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class JournalCaptureViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial state is Choose`() = runTest {
        val vm = JournalCaptureViewModel(FakeJournalRepo())

        vm.state.test {
            assertTrue(awaitItem() is CaptureUiState.Choose)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `startListening transitions to Listening`() = runTest {
        val vm = JournalCaptureViewModel(FakeJournalRepo())

        vm.state.test {
            awaitItem() // Choose
            vm.startListening()
            assertTrue(awaitItem() is CaptureUiState.Listening)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `stopAndSave transitions to Saved and persists note`() = runTest {
        val repo = FakeJournalRepo()
        val vm = JournalCaptureViewModel(repo)

        vm.state.test {
            awaitItem() // Choose
            vm.startListening()
            awaitItem() // Listening
            vm.stopAndSave()
            val saved = awaitItem()
            assertTrue(saved is CaptureUiState.Saved)
            assertFalse((saved as CaptureUiState.Saved).text.isBlank())
            cancelAndIgnoreRemainingEvents()
        }

        assertTrue("Note should be saved to repository", repo.savedNotes.isNotEmpty())
    }

    @Test
    fun `startTyping then updateTypedText reflects in state`() = runTest {
        val vm = JournalCaptureViewModel(FakeJournalRepo())

        vm.state.test {
            awaitItem() // Choose
            vm.startTyping()
            assertEquals("", (awaitItem() as CaptureUiState.Typing).text)

            vm.updateTypedText("My note")
            assertEquals("My note", (awaitItem() as CaptureUiState.Typing).text)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `saveTyped with non-blank text transitions to Saved and persists`() = runTest {
        val repo = FakeJournalRepo()
        val vm = JournalCaptureViewModel(repo)

        vm.state.test {
            awaitItem() // Choose
            vm.startTyping()
            awaitItem() // Typing("")
            vm.updateTypedText("Hello there")
            awaitItem() // Typing("Hello there")
            vm.saveTyped()
            val saved = awaitItem()
            assertTrue(saved is CaptureUiState.Saved)
            assertEquals("Hello there", (saved as CaptureUiState.Saved).text)
            cancelAndIgnoreRemainingEvents()
        }

        assertEquals(1, repo.savedNotes.size)
        assertEquals("Hello there", repo.savedNotes[0].body)
    }

    @Test
    fun `saveTyped with blank text does not transition`() = runTest {
        val repo = FakeJournalRepo()
        val vm = JournalCaptureViewModel(repo)

        vm.state.test {
            awaitItem() // Choose
            vm.startTyping()
            awaitItem() // Typing("")
            vm.updateTypedText("   ")
            awaitItem() // Typing("   ")
            vm.saveTyped() // should be a no-op
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }

        assertTrue("Nothing should be saved", repo.savedNotes.isEmpty())
    }
}

// ── Fake ─────────────────────────────────────────────────────────────────────

private class FakeJournalRepo : JournalRepository {
    val savedNotes = mutableListOf<JournalNote>()
    private val _notes = MutableStateFlow<List<JournalNote>>(emptyList())

    override fun getNotes(): Flow<List<JournalNote>> = _notes.asStateFlow()

    override suspend fun saveNote(note: JournalNote) {
        savedNotes += note
        _notes.update { listOf(note) + it }
    }

    override suspend fun deleteNote(id: String) {
        _notes.update { it.filter { n -> n.id != id } }
    }
}
