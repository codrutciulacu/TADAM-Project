package com.codrut.personal.finalprojecttadam.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import com.codrut.personal.finalprojecttadam.ui.components.BigEmoji
import com.codrut.personal.finalprojecttadam.ui.components.PastelCard
import com.codrut.personal.finalprojecttadam.ui.components.ScreenHeader
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.InkSoft
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.theme.toColor
import com.codrut.personal.finalprojecttadam.ui.viewmodel.MyDayViewModel

@Composable
fun MyDayScreen(
    onBack: () -> Unit,
    vm: MyDayViewModel = viewModel { MyDayViewModel(AppDependencies.dayPlanRepo) },
) {
    val items by vm.items.collectAsState()

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        ScreenHeader(title = "My Day", onBack = onBack)
        Text(
            "Today's Plan",
            color = InkSoft,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 20.dp,
                vertical = 4.dp
            )
        ) {
            items(items) { item ->
                PastelCard(color = SoftWhite, modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(item.color.toColor(), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            BigEmoji(item.emoji, size = 28)
                        }
                        Column(modifier = Modifier.padding(start = 16.dp)) {
                            Text(
                                item.title,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark
                            )
                            Text(item.time, fontSize = 14.sp, color = InkSoft)
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun MyDayScreenPreview() {
    MyDayScreen(onBack = {})
}
