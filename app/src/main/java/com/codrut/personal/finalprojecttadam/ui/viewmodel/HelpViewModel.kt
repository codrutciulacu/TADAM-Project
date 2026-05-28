package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.FamilyMember
import com.codrut.personal.finalprojecttadam.data.repository.FamilyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HelpViewModel(private val familyRepo: FamilyRepository) : ViewModel() {
    val primaryContact: StateFlow<FamilyMember?> = familyRepo.getFamilyMembers()
        .map { it.firstOrNull() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
