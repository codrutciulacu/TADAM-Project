package com.codrut.personal.finalprojecttadam.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val TadamColors = lightColorScheme(
    primary = LavenderDeep,
    onPrimary = InkDark,
    secondary = PeachDeep,
    onSecondary = InkDark,
    tertiary = MintDeep,
    background = Cream,
    onBackground = InkDark,
    surface = SoftWhite,
    onSurface = InkDark,
    surfaceVariant = Lavender,
    onSurfaceVariant = InkDark,
)

@Composable
fun FinalProjectTADAMTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TadamColors,
        typography = Typography,
        content = content
    )
}
