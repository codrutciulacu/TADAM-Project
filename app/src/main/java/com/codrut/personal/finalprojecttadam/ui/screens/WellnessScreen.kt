package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codrut.personal.finalprojecttadam.AppDependencies
import com.codrut.personal.finalprojecttadam.data.model.Mood
import com.codrut.personal.finalprojecttadam.ui.components.BigEmoji
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.ScreenHeader
import com.codrut.personal.finalprojecttadam.ui.components.VSpace
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.InkSoft
import com.codrut.personal.finalprojecttadam.ui.theme.LavenderDeep
import com.codrut.personal.finalprojecttadam.ui.theme.Mint
import com.codrut.personal.finalprojecttadam.ui.theme.Peach
import com.codrut.personal.finalprojecttadam.ui.theme.Rose
import com.codrut.personal.finalprojecttadam.ui.theme.Sky
import com.codrut.personal.finalprojecttadam.ui.viewmodel.WellnessViewModel

private data class MoodOption(val mood: Mood, val label: String, val emoji: String)

private val moodOptions = listOf(
    MoodOption(Mood.Good, "Good", "😊"),
    MoodOption(Mood.Okay, "Okay", "🙂"),
    MoodOption(Mood.Worried, "Worried", "😟"),
    MoodOption(Mood.Tired, "Tired", "😴"),
)

private fun Mood.tileColor() = when (this) {
    Mood.Good -> Mint
    Mood.Okay -> Sky
    Mood.Worried -> Peach
    Mood.Tired -> Rose
}

@Composable
fun WellnessScreen(
    onBack: () -> Unit,
    vm: WellnessViewModel = viewModel { WellnessViewModel(AppDependencies.wellnessRepo) },
) {
    val uiState by vm.uiState.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        ScreenHeader(title = "Wellness", onBack = onBack)
        Text(
            if (uiState.saved) "You're feeling ${uiState.selectedMood?.name?.lowercase()} today."
            else "How do you feel today?",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = InkDark,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        Text(
            if (uiState.saved) "Tap to change." else "Tap the one that fits.",
            fontSize = 14.sp,
            color = InkSoft,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        VSpace(16)
        moodOptions.chunked(2).forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                row.forEach { option ->
                    val isSelected = uiState.selectedMood == option.mood
                    PastelCard(
                        color = option.mood.tileColor(),
                        modifier = Modifier
                            .weight(1f)
                            .height(120.dp)
                            .then(
                                if (isSelected) Modifier.border(3.dp, LavenderDeep, RoundedCornerShape(24.dp))
                                else Modifier
                            ),
                        onClick = { vm.selectMood(option.mood) }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            BigEmoji(option.emoji, size = 40)
                            Text(
                                option.label,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark
                            )
                        }
                    }
                }
            }
            VSpace(12)
        }
    }
}

@Preview
@Composable
fun WellnessScreenPreview() {
    WellnessScreen(onBack = {})
}
