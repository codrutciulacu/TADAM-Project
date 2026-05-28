package com.codrut.personal.finalprojecttadam.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.codrut.personal.finalprojecttadam.ui.screens.FamilyScreen
import com.codrut.personal.finalprojecttadam.ui.screens.HelpScreen
import com.codrut.personal.finalprojecttadam.ui.screens.HomeScreen
import com.codrut.personal.finalprojecttadam.ui.screens.JournalCaptureScreen
import com.codrut.personal.finalprojecttadam.ui.screens.JournalScreen
import com.codrut.personal.finalprojecttadam.ui.screens.MemoryBookScreen
import com.codrut.personal.finalprojecttadam.ui.screens.MyDayScreen
import com.codrut.personal.finalprojecttadam.ui.screens.WellnessScreen

enum class Screen { Home, MyDay, Family, MemoryBook, Journal, JournalCapture, Wellness, Help }

@Composable
fun TadamApp() {
    var current by remember { mutableStateOf(Screen.Home) }
    val back: () -> Unit = { current = Screen.Home }

    when (current) {
        Screen.Home -> HomeScreen(onNavigate = { current = it })
        Screen.MyDay -> MyDayScreen(onBack = back)
        Screen.Family -> FamilyScreen(onBack = back)
        Screen.MemoryBook -> MemoryBookScreen(onBack = back)
        Screen.Journal -> JournalScreen(
            onBack = back,
            onNewNote = { current = Screen.JournalCapture }
        )
        Screen.JournalCapture -> JournalCaptureScreen(onDone = { current = Screen.Journal })
        Screen.Wellness -> WellnessScreen(onBack = back)
        Screen.Help -> HelpScreen(onBack = back)
    }
}
