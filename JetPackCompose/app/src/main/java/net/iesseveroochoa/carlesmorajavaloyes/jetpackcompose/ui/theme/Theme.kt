package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme

import android.app.Activity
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
    primary = Color(0xFFE9A98E),
    onPrimary = Color(0xFF4A1D0C),
    primaryContainer = Color(0xFF5E3A2C),
    onPrimaryContainer = Color(0xFFFFDCCF),

    secondary = Color(0xFFDBC4B8),
    onSecondary = Color(0xFF2E211B),
    secondaryContainer = Color(0xFF4A362D),
    onSecondaryContainer = Color(0xFFF6DFD3),

    tertiary = goldSoft,
    onTertiary = Color(0xFF422C0E),

    background = darkBackground,
    onBackground = darkTextStrong,
    surface = darkSurface,
    onSurface = darkTextStrong,
    surfaceVariant = Color(0xFF4A3B32),
    onSurfaceVariant = darkTextSoft,
    outline = Color(0xFF9A877C),

    surfaceDim = Color(0xFF14100E),
    surfaceBright = Color(0xFF3A2E27),
    surfaceContainerLowest = Color(0xFF0F0C0A),
    surfaceContainerLow = Color(0xFF1A1411),
    surfaceContainer = Color(0xFF1E1815),
    surfaceContainerHigh = Color(0xFF29211C),
    surfaceContainerHighest = Color(0xFF342A24)
)

private val LightColorScheme = lightColorScheme(
    primary = principalColor,
    onPrimary = Color.White,
    primaryContainer = terracottaSoft,
    onPrimaryContainer = terracottaDeep,

    secondary = taupe,
    onSecondary = Color.White,
    secondaryContainer = taupeSoft,
    onSecondaryContainer = taupeDeep,

    tertiary = gold,
    onTertiary = Color.White,

    background = creamBackground,
    onBackground = textStrong,
    surface = surfaceWarm,
    onSurface = textStrong,
    surfaceVariant = Color(0xFFF1E6DD),
    onSurfaceVariant = textSoft,
    outline = Color(0xFFB7A79C),

    surfaceDim = Color(0xFFE4D6CA),
    surfaceBright = Color(0xFFFFFCF8),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFDF8F3),
    surfaceContainer = Color(0xFFF8F0E8),
    surfaceContainerHigh = Color(0xFFF3E9DF),
    surfaceContainerHighest = Color(0xFFEEE2D7)
)

@Composable
fun JetPackComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // El diseño usa una paleta propia para mantener la identidad de la app.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
