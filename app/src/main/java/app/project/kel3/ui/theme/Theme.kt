package app.project.kel3.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimaryPurple,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkSurfaceVariant,
    onPrimaryContainer = DarkTextPrimary,
    secondary = PrimaryPurpleLight,
    onSecondary = Color.White,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = DarkTextPrimary,
    tertiary = WarmAmber,
    onTertiary = Color.Black,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = Color(0xFF3E3763),
    error = Color(0xFFF87171),
    onError = Color.Black,
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    onPrimary = Color.White,
    primaryContainer = PastelLavenderCard,
    onPrimaryContainer = DeepIndigoText,
    secondary = SuccessGreen,
    onSecondary = Color.White,
    secondaryContainer = PastelGreenBg,
    onSecondaryContainer = DeepIndigoText,
    tertiary = WarmAmber,
    onTertiary = Color.White,
    tertiaryContainer = PastelAmberBg,
    onTertiaryContainer = DeepIndigoText,
    background = PastelPurpleBg,
    onBackground = DeepIndigoText,
    surface = CardWhite,
    onSurface = DeepIndigoText,
    surfaceVariant = PastelLavenderCard,
    onSurfaceVariant = MutedSlateText,
    outline = SoftLavenderBorder,
    error = AlertRed,
    onError = Color.White,
    errorContainer = SoftRedBg,
    onErrorContainer = AlertRed,
)

@Composable
fun KosBudgetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KosBudgetTypography,
        content = content,
    )
}
