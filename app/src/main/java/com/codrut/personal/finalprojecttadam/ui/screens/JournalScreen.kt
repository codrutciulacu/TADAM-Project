package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codrut.personal.finalprojecttadam.AppDependencies
import com.codrut.personal.finalprojecttadam.data.model.JournalNote
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.ScreenHeader
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.InkSoft
import com.codrut.personal.finalprojecttadam.ui.theme.LavenderDeep
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.theme.toColor
import com.codrut.personal.finalprojecttadam.ui.viewmodel.JournalViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun JournalScreen(
    onBack: () -> Unit,
    onNewNote: () -> Unit,
    vm: JournalViewModel = viewModel { JournalViewModel(AppDependencies.journalRepo) },
) {
    val notes by vm.notes.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        ScreenHeader(title = "My Notes", onBack = onBack)
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 20.dp,
                vertical = 8.dp
            )
        ) {
            items(notes) { note ->
                PastelCard(color = note.color.toColor(), modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Text(note.timestampMs.toNoteLabel(), fontSize = 12.sp, color = InkSoft)
                        Text(
                            note.body,
                            fontSize = 16.sp,
                            color = InkDark,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                }
            }
        }
        Button(
            onClick = onNewNote,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LavenderDeep)
        ) {
            Text(
                "+ New Note",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = SoftWhite
            )
        }
    }
}

private fun Long.toNoteLabel(): String {
    val now = Calendar.getInstance()
    val noteDay = Calendar.getInstance().apply { timeInMillis = this@toNoteLabel }
    val timeStr = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(this))
    return when {
        now.get(Calendar.DAY_OF_YEAR) == noteDay.get(Calendar.DAY_OF_YEAR) -> "Today, $timeStr"
        now.get(Calendar.DAY_OF_YEAR) - noteDay.get(Calendar.DAY_OF_YEAR) == 1 -> "Yesterday, $timeStr"
        else -> SimpleDateFormat("EEEE, h:mm a", Locale.getDefault()).format(Date(this))
    }
}

@Preview
@Composable
fun JournalScreenPreview() {
    JournalScreen(onBack = {}, onNewNote = {})
}
