package com.codrut.personal.finalprojecttadam.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codrut.personal.finalprojecttadam.data.repository.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class HomeUiState(
    val userName: String = "",
    val todayLabel: String = "",
)

class HomeViewModel(private val userRepo: UserRepository) : ViewModel() {
    val uiState: StateFlow<HomeUiState> = userRepo.getUser()
        .map { user ->
            HomeUiState(
                userName = user.name,
                todayLabel = SimpleDateFormat("EEEE, MMM d", Locale.getDefault()).format(Date()),
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
