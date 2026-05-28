package com.codrut.personal.finalprojecttadam.viewmodel

import app.cash.turbine.test
import com.codrut.personal.finalprojecttadam.data.model.Mood
import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import com.codrut.personal.finalprojecttadam.data.repository.WellnessRepository
import com.codrut.personal.finalprojecttadam.ui.viewmodel.WellnessViewModel
import com.codrut.personal.finalprojecttadam.util.MainDispatcherRule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class WellnessViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial state has no mood selected`() = runTest {
        val vm = WellnessViewModel(FakeWellnessRepository())

        vm.uiState.test {
            val state = awaitItem()
            assertNull(state.selectedMood)
            assertFalse(state.saved)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `selectMood updates selectedMood in state`() = runTest {
        val vm = WellnessViewModel(FakeWellnessRepository())

        vm.uiState.test {
            awaitItem() // initial: no mood

            vm.selectMood(Mood.Good)
            val state = awaitItem()
            assertEquals(Mood.Good, state.selectedMood)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `selectMood sets saved flag to true`() = runTest {
        val vm = WellnessViewModel(FakeWellnessRepository())

        vm.uiState.test {
            awaitItem() // initial
            vm.selectMood(Mood.Tired)
            assertTrue(awaitItem().saved)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `selecting different mood updates state`() = runTest {
        val vm = WellnessViewModel(FakeWellnessRepository())

        vm.uiState.test {
            awaitItem() // initial
            vm.selectMood(Mood.Good)
            assertEquals(Mood.Good, awaitItem().selectedMood)
            vm.selectMood(Mood.Worried)
            assertEquals(Mood.Worried, awaitItem().selectedMood)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `persisted mood from repository is shown on launch`() = runTest {
        val repo = FakeWellnessRepository()
        repo.saveMoodEntry(MoodEntry("1", System.currentTimeMillis(), Mood.Okay))

        val vm = WellnessViewModel(repo)

        vm.uiState.test {
            val state = awaitItem()
            assertEquals(Mood.Okay, state.selectedMood)
            assertTrue(state.saved)
            cancelAndIgnoreRemainingEvents()
        }
    }
}

// ── Fake ─────────────────────────────────────────────────────────────────────

private class FakeWellnessRepository : WellnessRepository {
    private val _mood = MutableStateFlow<MoodEntry?>(null)

    override fun getTodayMood(): Flow<MoodEntry?> = _mood.asStateFlow()

    override suspend fun saveMoodEntry(entry: MoodEntry) {
        _mood.value = entry
    }
}
