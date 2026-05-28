package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.Mood
import com.codrut.personal.finalprojecttadam.data.model.MoodEntry
import com.codrut.personal.finalprojecttadam.data.repository.WellnessRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

data class WellnessUiState(
    val selectedMood: Mood? = null,
    val saved: Boolean = false,
)

class WellnessViewModel(private val repo: WellnessRepository) : ViewModel() {
    val uiState: StateFlow<WellnessUiState> = repo.getTodayMood()
        .map { entry -> WellnessUiState(selectedMood = entry?.mood, saved = entry != null) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WellnessUiState())

    fun selectMood(mood: Mood) {
        viewModelScope.launch {
            repo.saveMoodEntry(
                MoodEntry(
                    id = UUID.randomUUID().toString(),
                    dateMs = System.currentTimeMillis(),
                    mood = mood,
                )
            )
        }
    }
}
