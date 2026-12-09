package app.project.kel3.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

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
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = KosBudgetTypography,
        content = content,
    )
}
