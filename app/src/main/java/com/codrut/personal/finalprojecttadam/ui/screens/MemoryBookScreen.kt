package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.codrut.personal.finalprojecttadam.ui.components.BigEmoji
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.ScreenHeader
import com.codrut.personal.finalprojecttadam.ui.components.VSpace
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.LavenderDeep
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.theme.toColor
import com.codrut.personal.finalprojecttadam.ui.viewmodel.MemoryBookViewModel

@Composable
fun MemoryBookScreen(
    onBack: () -> Unit,
    vm: MemoryBookViewModel = viewModel { MemoryBookViewModel(AppDependencies.memoryBookRepo) },
) {
    val albums by vm.albums.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(bottom = 16.dp)
    ) {
        ScreenHeader(title = "Memory Book", onBack = onBack)
        VSpace(8)
        albums.chunked(2).forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { album ->
                    PastelCard(
                        color = album.color.toColor(),
                        modifier = Modifier
                            .weight(1f)
                            .height(120.dp)
                    ) {
                        Column(
                            verticalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            BigEmoji(album.emoji, size = 36)
                            Text(
                                album.name,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark
                            )
                        }
                    }
                }
                if (row.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
            VSpace(12)
        }
        VSpace(8)
        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LavenderDeep)
        ) {
            Text(
                "View All Photos",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = SoftWhite
            )
        }
    }
}

@Preview
@Composable
fun MemoryBookScreenPreview() {
    MemoryBookScreen(onBack = {})
}
