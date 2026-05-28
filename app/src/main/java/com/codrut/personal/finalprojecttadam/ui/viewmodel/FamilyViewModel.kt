package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.FamilyMember
import com.codrut.personal.finalprojecttadam.data.repository.FamilyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class FamilyViewModel(private val repo: FamilyRepository) : ViewModel() {
    val members: StateFlow<List<FamilyMember>> = repo.getFamilyMembers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
