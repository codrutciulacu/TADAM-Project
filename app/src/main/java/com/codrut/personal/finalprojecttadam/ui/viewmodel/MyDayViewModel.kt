package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.model.DayPlanItem
import com.codrut.personal.finalprojecttadam.data.repository.DayPlanRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MyDayViewModel(private val repo: DayPlanRepository) : ViewModel() {
    val items: StateFlow<List<DayPlanItem>> = repo.getDayPlan()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
