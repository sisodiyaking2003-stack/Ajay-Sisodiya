package com.dhanno.assistant.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DhannoDarkColorScheme = darkColorScheme(
    primary = DhannoPurple,
    onPrimary = Color(0xFF140D2E),
    primaryContainer = DhannoPurpleContainer,
    onPrimaryContainer = DhannoTextPrimary,
    secondary = DhannoBlue,
    onSecondary = Color(0xFF042235),
    secondaryContainer = DhannoBlueContainer,
    onSecondaryContainer = DhannoTextPrimary,
    tertiary = StatusWorking,
    onTertiary = Color(0xFF06291D),
    tertiaryContainer = StatusWorkingBg,
    onTertiaryContainer = StatusWorking,
    background = DhannoBg,
    onBackground = DhannoTextPrimary,
    surface = DhannoSurfaceLow,
    onSurface = DhannoTextPrimary,
    surfaceVariant = DhannoSurface,
    onSurfaceVariant = DhannoTextSecondary,
    surfaceContainerLowest = DhannoBg,
    surfaceContainerLow = DhannoSurfaceLow,
    surfaceContainer = DhannoSurface,
    surfaceContainerHigh = DhannoSurfaceHigh,
    surfaceContainerHighest = DhannoSurfaceBright,
    outline = DhannoOutline,
    outlineVariant = DhannoOutlineSubtle,
    error = StatusBlocked,
    onError = Color(0xFF2B0710),
    errorContainer = StatusBlockedBg,
    onErrorContainer = StatusBlocked
)

// Optional high-contrast light fallback if user disables dark mode in Settings
private val DhannoLightColorScheme = lightColorScheme(
    primary = Color(0xFF6342D8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDE7FF),
    onPrimaryContainer = Color(0xFF22115C),
    secondary = Color(0xFF0077B6),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD9F0FF),
    onSecondaryContainer = Color(0xFF04283D),
    tertiary = Color(0xFF0E8F64),
    onTertiary = Color.White,
    background = Color(0xFFF6F6FB),
    onBackground = Color(0xFF141522),
    surface = Color.White,
    onSurface = Color(0xFF141522),
    surfaceVariant = Color(0xFFECEDF6),
    onSurfaceVariant = Color(0xFF474963),
    outline = Color(0xFFC5C7DC),
    outlineVariant = Color(0xFFE0E1EE),
    error = Color(0xFFBA2638),
    onError = Color.White
)

val DhannoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DhannoTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DhannoDarkColorScheme else DhannoLightColorScheme,
        typography = DhannoTypography,
        shapes = DhannoShapes,
        content = content
    )
}
