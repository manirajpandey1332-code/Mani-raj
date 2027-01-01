package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = DpsEmerald,
    onPrimary = CrispWhite,
    primaryContainer = DpsEmeraldContainer,
    onPrimaryContainer = OnDpsEmeraldContainer,
    secondary = AcademicGold,
    onSecondary = OnAcademicGold,
    secondaryContainer = AcademicGoldLight,
    onSecondaryContainer = OnAcademicGold,
    tertiary = StatusInfoBlue,
    onTertiary = CrispWhite,
    tertiaryContainer = StatusInfoBg,
    onTertiaryContainer = Color(0xFF0A2463),
    background = SoftAlabaster,
    onBackground = SlateInk,
    surface = CrispWhite,
    onSurface = SlateInk,
    surfaceVariant = AlabasterContainer,
    onSurfaceVariant = MutedInk,
    outline = SubtleBorder,
    outlineVariant = Color(0xFFE3EAE7),
    error = StatusAbsentRed,
    onError = CrispWhite,
    errorContainer = StatusAbsentBg,
    onErrorContainer = Color(0xFF7F1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF4EB892),
    onPrimary = Color(0xFF04261B),
    primaryContainer = Color(0xFF0D4634),
    onPrimaryContainer = Color(0xFFBFE9D9),
    secondary = AcademicGold,
    onSecondary = OnAcademicGold,
    secondaryContainer = Color(0xFF4D3E0B),
    onSecondaryContainer = AcademicGoldLight,
    tertiary = Color(0xFF93C5FD),
    onTertiary = Color(0xFF0A2463),
    tertiaryContainer = StatusInfoBgDark,
    onTertiaryContainer = Color(0xFFDBEAFE),
    background = ForestCharcoal,
    onBackground = DarkInk,
    surface = MutedEmeraldSurface,
    onSurface = DarkInk,
    surfaceVariant = MutedEmeraldHigh,
    onSurfaceVariant = DarkMutedInk,
    outline = MutedEmeraldOutline,
    outlineVariant = Color(0xFF23352F),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = StatusAbsentBgDark,
    onErrorContainer = Color(0xFFFECACA)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun RnsDpsTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
