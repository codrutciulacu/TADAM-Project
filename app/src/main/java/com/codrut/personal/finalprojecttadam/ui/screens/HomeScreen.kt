package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codrut.personal.finalprojecttadam.AppDependencies
import com.codrut.personal.finalprojecttadam.ui.Screen
import com.codrut.personal.finalprojecttadam.ui.components.BigEmoji
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.VSpace
import com.codrut.personal.finalprojecttadam.ui.theme.Butter
import com.codrut.personal.finalprojecttadam.ui.theme.Coral
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.InkSoft
import com.codrut.personal.finalprojecttadam.ui.theme.Lavender
import com.codrut.personal.finalprojecttadam.ui.theme.Mint
import com.codrut.personal.finalprojecttadam.ui.theme.Peach
import com.codrut.personal.finalprojecttadam.ui.theme.Rose
import com.codrut.personal.finalprojecttadam.ui.theme.Sky
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.viewmodel.HomeViewModel
import java.util.Calendar

@Composable
fun HomeScreen(
    onNavigate: (Screen) -> Unit,
    vm: HomeViewModel = viewModel { HomeViewModel(AppDependencies.userRepo) },
) {
    val state by vm.uiState.collectAsState()

    val greeting = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
        in 5..11 -> "Good Morning,"
        in 12..17 -> "Good Afternoon,"
        else -> "Good Evening,"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Text(text = greeting, fontSize = 22.sp, color = InkSoft)
        Text(
            text = state.userName,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark,
        )
        VSpace(20)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PastelCard(color = SoftWhite, modifier = Modifier.weight(1f)) {
                Column {
                    Text("Today", fontSize = 14.sp, color = InkSoft)
                    Text(
                        state.todayLabel,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = InkDark
                    )
                }
            }
            PastelCard(color = Sky, modifier = Modifier.width(120.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    BigEmoji("⛅", size = 28)
                    Text("24°C", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = InkDark)
                    Text("Partly Cloudy", fontSize = 11.sp, color = InkSoft)
                }
            }
        }
        VSpace(20)

        val tiles = listOf(
            FeatureTile("My Day", "📅", Peach, Screen.MyDay),
            FeatureTile("Family", "👨‍👩‍👧", Rose, Screen.Family),
            FeatureTile("Memory\nBook", "📖", Lavender, Screen.MemoryBook),
            FeatureTile("Journal", "📝", Mint, Screen.Journal),
            FeatureTile("Wellness", "💚", Butter, Screen.Wellness),
            FeatureTile("Help", "🆘", Coral, Screen.Help),
        )
        tiles.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { tile ->
                    PastelCard(
                        color = tile.color,
                        modifier = Modifier
                            .weight(1f)
                            .height(120.dp),
                        onClick = { onNavigate(tile.target) }
                    ) {
                        Column(
                            verticalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            BigEmoji(tile.emoji, size = 32)
                            Text(
                                tile.label,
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

private data class FeatureTile(
    val label: String,
    val emoji: String,
    val color: Color,
    val target: Screen,
)

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen(onNavigate = {})
}
