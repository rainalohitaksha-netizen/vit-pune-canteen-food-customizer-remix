package com.example.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val CanteenLightColorScheme = lightColorScheme(
    primary = SunnyYellow,
    onPrimary = InkBlack,
    primaryContainer = WarmHighlightBg,
    onPrimaryContainer = InkBlack,
    secondary = MintGreen,
    onSecondary = Color.White,
    secondaryContainer = MintBg,
    onSecondaryContainer = InkBlack,
    tertiary = CoralOrange,
    onTertiary = Color.White,
    tertiaryContainer = CoralBg,
    onTertiaryContainer = InkBlack,
    background = CreamBg,
    onBackground = InkBlack,
    surface = CreamSurface,
    onSurface = InkBlack,
    surfaceVariant = SoftBeige,
    onSurfaceVariant = MutedText,
    outline = OutlineBlack,
    outlineVariant = SubtleOutline,
    error = NonVegRed,
    onError = Color.White
)

private val CanteenDarkColorScheme = darkColorScheme(
    primary = SunnyYellow,
    onPrimary = InkBlack,
    primaryContainer = Color(0xFF4A3800),
    onPrimaryContainer = Color(0xFFFFE699),
    secondary = MintGreen,
    onSecondary = InkBlack,
    secondaryContainer = Color(0xFF0E3D2A),
    onSecondaryContainer = MintBg,
    background = Color(0xFF161512),
    onBackground = Color(0xFFFDFBF0),
    surface = Color(0xFF211F1B),
    onSurface = Color(0xFFFDFBF0),
    surfaceVariant = Color(0xFF2D2A24),
    onSurfaceVariant = Color(0xFFB5B0A4),
    outline = Color(0xFF4A463D),
    error = Color(0xFFFF5252),
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Warm cream & crisp ink-outline aesthetic
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> CanteenDarkColorScheme
        else -> CanteenLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
