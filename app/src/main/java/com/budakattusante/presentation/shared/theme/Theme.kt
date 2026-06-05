package com.budakattusante.presentation.shared.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val TribalColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Color.White,
    primaryContainer = LeafGreen,
    onPrimaryContainer = ForestGreenDark,
    secondary = BarkBrown,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE0CC),
    onSecondaryContainer = BarkBrown,
    tertiary = HoneyGold,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFF3E0),
    onTertiaryContainer = Color(0xFF5C3D00),
    background = Parchment,
    onBackground = TextOnParchment,
    surface = Color.White,
    onSurface = TextOnParchment,
    surfaceVariant = LeafGreen,
    onSurfaceVariant = TextSecondary,
    error = TerracottaRed,
    onError = Color.White,
    outline = Color(0xFFB0B0B0)
)

private val TribalShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun BudakattuSanteTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TribalColorScheme,
        typography = TribalTypography,
        shapes = TribalShapes,
        content = content
    )
}
