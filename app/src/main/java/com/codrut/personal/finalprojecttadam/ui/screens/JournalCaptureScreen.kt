package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codrut.personal.finalprojecttadam.AppDependencies
import com.codrut.personal.finalprojecttadam.ui.components.BigEmoji
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.ScreenHeader
import com.codrut.personal.finalprojecttadam.ui.components.VSpace
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.InkSoft
import com.codrut.personal.finalprojecttadam.ui.theme.Lavender
import com.codrut.personal.finalprojecttadam.ui.theme.LavenderDeep
import com.codrut.personal.finalprojecttadam.ui.theme.Mint
import com.codrut.personal.finalprojecttadam.ui.theme.Peach
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.viewmodel.CaptureUiState
import com.codrut.personal.finalprojecttadam.ui.viewmodel.JournalCaptureViewModel

@Composable
fun JournalCaptureScreen(
    onDone: () -> Unit,
    vm: JournalCaptureViewModel = viewModel { JournalCaptureViewModel(AppDependencies.journalRepo) },
) {
    val state by vm.state.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        ScreenHeader(
            title = when (state) {
                is CaptureUiState.Choose -> "Journal"
                is CaptureUiState.Listening -> "Listening..."
                is CaptureUiState.Typing -> "Write a Note"
                is CaptureUiState.Saved -> "Note Saved!"
            },
            onBack = onDone,
        )
        when (val s = state) {
            is CaptureUiState.Choose -> ChooseCapture(
                onSpeak = { vm.startListening() },
                onType = { vm.startTyping() },
            )
            is CaptureUiState.Listening -> ListeningView(onStop = { vm.stopAndSave() })
            is CaptureUiState.Typing -> TypingView(
                text = s.text,
                onTextChange = { vm.updateTypedText(it) },
                onSave = { vm.saveTyped() },
            )
            is CaptureUiState.Saved -> SavedView(text = s.text, onDone = onDone)
        }
    }
}

@Composable
private fun ChooseCapture(onSpeak: () -> Unit, onType: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            "How would you like to capture?",
            fontSize = 18.sp,
            color = InkSoft,
            textAlign = TextAlign.Center,
        )
        VSpace(32)
        PastelCard(
            color = Peach,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            onClick = onSpeak,
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                BigEmoji("🎙️", size = 44)
                VSpace(4)
                Text("Speak", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = InkDark)
                Text("Tap to talk", fontSize = 13.sp, color = InkSoft)
            }
        }
        VSpace(16)
        PastelCard(
            color = Mint,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            onClick = onType,
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                BigEmoji("⌨️", size = 44)
                VSpace(4)
                Text("Type", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = InkDark)
                Text("Write a note", fontSize = 13.sp, color = InkSoft)
            }
        }
    }
}

@Composable
private fun ListeningView(onStop: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("I'm listening...", fontSize = 18.sp, color = InkSoft, textAlign = TextAlign.Center)
        VSpace(40)
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Lavender, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(LavenderDeep, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                BigEmoji("🎙️", size = 64)
            }
        }
        VSpace(40)
        Button(
            onClick = onStop,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LavenderDeep),
        ) {
            Text("Stop & Save", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = SoftWhite)
        }
    }
}

@Composable
private fun TypingView(text: String, onTextChange: (String) -> Unit, onSave: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            placeholder = { Text("Write your note here...", color = InkSoft) },
            shape = RoundedCornerShape(16.dp),
        )
        VSpace(20)
        Button(
            onClick = onSave,
            enabled = text.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LavenderDeep),
        ) {
            Text("Save Note", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = SoftWhite)
        }
    }
}

@Composable
private fun SavedView(text: String, onDone: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Here's what I wrote:", fontSize = 16.sp, color = InkSoft)
        VSpace(12)
        PastelCard(color = Peach, modifier = Modifier.fillMaxWidth()) {
            Text(text, fontSize = 16.sp, color = InkDark)
        }
        VSpace(20)
        Button(
            onClick = onDone,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SoftWhite),
        ) {
            Text("Done", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = InkDark)
        }
    }
}

@Preview
@Composable
fun JournalCaptureScreenPreview() {
    JournalCaptureScreen(onDone = {})
}
