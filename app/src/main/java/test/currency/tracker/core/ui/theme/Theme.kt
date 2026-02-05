package test.currency.tracker.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

val LightColorScheme = lightColorScheme(
    // Primary
    primary = Color(0xFF0A2FA7),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDEE4F8),
    onPrimaryContainer = Color(0xFF0A2FA7),

    // Secondary
    secondary = Color(0xFF9DACDC),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDEE4F8),
    onSecondaryContainer = Color(0xFF343138),

    // Tertiary
    tertiary = Color(0xFFFFB800),
    onTertiary = Color(0xFF343138),
    tertiaryContainer = Color(0xFFFFE7A3),
    onTertiaryContainer = Color(0xFF343138),

    // Background & Surface
    background = Color(0xFFFFFFFF),      // default
    onBackground = Color(0xFF343138),

    surface = Color(0xFFF6F6F6),
    onSurface = Color(0xFF343138),

    surfaceVariant = Color(0xFFF0F2F8),   // card
    onSurfaceVariant = Color(0xFF767676),

    // Outline & Divider
    outline = Color(0xFFEBEBEB),

    // Error
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B)
)

@Composable
fun TestCurrencyTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> LightColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}