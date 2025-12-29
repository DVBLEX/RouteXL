package org.kmp.routexl.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MapGreen = Color(0xFF2D5A27)
private val MapGreenLight = Color(0xFF4A7C42)
private val MapGreenDark = Color(0xFF1A3A18)
private val GoldAccent = Color(0xFFD4AF37)
private val GoldAccentLight = Color(0xFFE6C860)
private val WarmCream = Color(0xFFFFF8E7)
private val DarkSlate = Color(0xFF1E2A38)
private val DeepNavy = Color(0xFF0F1922)
private val MutedTeal = Color(0xFF3D6B6B)
private val CoralRed = Color(0xFFE57373)
private val SoftWhite = Color(0xFFFAFAFA)

private val LightColorScheme = lightColorScheme(
    primary = MapGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD4E8D1),
    onPrimaryContainer = MapGreenDark,
    secondary = GoldAccent,
    onSecondary = DarkSlate,
    secondaryContainer = Color(0xFFFFF0CC),
    onSecondaryContainer = Color(0xFF3D3000),
    tertiary = MutedTeal,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCCE5E5),
    onTertiaryContainer = Color(0xFF1A3D3D),
    error = CoralRed,
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = WarmCream,
    onBackground = DarkSlate,
    surface = SoftWhite,
    onSurface = DarkSlate,
    surfaceVariant = Color(0xFFE8E0D5),
    onSurfaceVariant = Color(0xFF4A4539),
    outline = Color(0xFF7A7567),
    outlineVariant = Color(0xFFCBC4B4)
)

private val DarkColorScheme = darkColorScheme(
    primary = MapGreenLight,
    onPrimary = Color.White,
    primaryContainer = MapGreenDark,
    onPrimaryContainer = Color(0xFFD4E8D1),
    secondary = GoldAccentLight,
    onSecondary = Color(0xFF3D3000),
    secondaryContainer = Color(0xFF5C4A00),
    onSecondaryContainer = Color(0xFFFFF0CC),
    tertiary = Color(0xFF8AC4C4),
    onTertiary = Color(0xFF003737),
    tertiaryContainer = Color(0xFF1A4D4D),
    onTertiaryContainer = Color(0xFFCCE5E5),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = DeepNavy,
    onBackground = Color(0xFFE2E2E6),
    surface = DarkSlate,
    onSurface = Color(0xFFE2E2E6),
    surfaceVariant = Color(0xFF3A4550),
    onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099),
    outlineVariant = Color(0xFF44474F)
)

/**
 * Composable function that applies the RouteXL application theme.
 * This theme uses a cartography-inspired color scheme with forest green and gold accents
 *
 * @param darkTheme whether to use dark theme, defaults to system setting
 * @param content the content to be themed
 */
@Composable
fun RouteXLTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
