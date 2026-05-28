package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.data.repository.JournalRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class JournalViewModel(private val repo: JournalRepository) : ViewModel() {
    val notes: StateFlow<List<JournalNote>> = repo.getNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
