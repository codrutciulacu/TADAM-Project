package com.codrut.personal.finalprojecttadam.ui.theme

import androidx.compose.ui.graphics.Color
import com.codrut.personal.finalprojecttadam.data.model.ColorToken

fun ColorToken.toColor(): Color = when (this) {
    ColorToken.Peach -> Peach
    ColorToken.Rose -> Rose
    ColorToken.Lavender -> Lavender
    ColorToken.Mint -> Mint
    ColorToken.Butter -> Butter
    ColorToken.Sky -> Sky
    ColorToken.Coral -> Coral
    ColorToken.SoftWhite -> SoftWhite
}
