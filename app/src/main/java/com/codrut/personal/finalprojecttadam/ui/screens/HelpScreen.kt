package com.codrut.personal.finalprojecttadam.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
import com.codrut.personal.finalprojecttadam.ui.theme.Coral
import com.codrut.personal.finalprojecttadam.ui.theme.CoralDeep
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.InkDark
import com.codrut.personal.finalprojecttadam.ui.theme.Mint
import com.codrut.personal.finalprojecttadam.ui.theme.Peach
import com.codrut.personal.finalprojecttadam.ui.theme.Sky
import com.codrut.personal.finalprojecttadam.ui.theme.SoftWhite
import com.codrut.personal.finalprojecttadam.ui.viewmodel.HelpViewModel

private data class HelpAction(
    val label: String,
    val emoji: String,
    val color: Color,
    val textColor: Color = InkDark,
    val phone: String? = null,
)

@Composable
fun HelpScreen(
    onBack: () -> Unit,
    vm: HelpViewModel = viewModel { HelpViewModel(AppDependencies.familyRepo) },
) {
    val primaryContact by vm.primaryContact.collectAsState()
    val context = LocalContext.current

    val actions = listOf(
        HelpAction("Call Family", "📞", Mint, phone = primaryContact?.phoneNumber),
        HelpAction("Call Emergency", "🚨", CoralDeep, textColor = SoftWhite, phone = "112"),
        HelpAction("Find Lost Item", "🔍", Sky),
        HelpAction("Need Help Now", "🆘", Peach),
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        ScreenHeader(title = "Help", onBack = onBack)
        Text(
            "How can we help you?",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = InkDark,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        VSpace(8)
        actions.forEach { action ->
            PastelCard(
                color = action.color,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(80.dp),
                onClick = {
                    action.phone?.let { number ->
                        context.startActivity(
                            Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
                        )
                    }
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BigEmoji(action.emoji, size = 36)
                    Text(
                        action.label,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = action.textColor,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }
            }
            VSpace(12)
        }
    }
}

@Preview
@Composable
fun HelpScreenPreview() {
    HelpScreen(onBack = {})
}
