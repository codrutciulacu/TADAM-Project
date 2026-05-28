package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.ColorToken
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

sealed class CaptureUiState {
    object Choose : CaptureUiState()
    object Listening : CaptureUiState()
    data class Typing(val text: String = "") : CaptureUiState()
    data class Saved(val text: String) : CaptureUiState()
}

class JournalCaptureViewModel(private val repo: JournalRepository) : ViewModel() {
    private val _state = MutableStateFlow<CaptureUiState>(CaptureUiState.Choose)
    val state: StateFlow<CaptureUiState> = _state.asStateFlow()

    fun startListening() {
        _state.value = CaptureUiState.Listening
    }

    fun startTyping() {
        _state.value = CaptureUiState.Typing()
    }

    fun updateTypedText(text: String) {
        _state.value = CaptureUiState.Typing(text)
    }

    fun stopAndSave() {
        // In real app this text would come from STT
        val transcribed = "Today I went for a walk in the morning and the weather was wonderful. I felt happy."
        persistAndTransition(transcribed)
    }

    fun saveTyped() {
        val text = (_state.value as? CaptureUiState.Typing)?.text?.takeIf { it.isNotBlank() } ?: return
        persistAndTransition(text)
    }

    private fun persistAndTransition(text: String) {
        viewModelScope.launch {
            repo.saveNote(
                JournalNote(
                    id = UUID.randomUUID().toString(),
                    timestampMs = System.currentTimeMillis(),
                    body = text,
                    color = ColorToken.Peach,
                )
            )
            _state.value = CaptureUiState.Saved(text)
        }
    }
}
