package app.huda.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val HudaPrimary = Color(0xFF09090B)
val HudaPrimaryContainer = Color(0xFF18181B)
val HudaPrimaryFixed = Color(0xFF27272A)
val HudaPrimaryFixedDim = Color(0xFF3F3F46)
val HudaSecondary = Color(0xFF0284C7)
val HudaSecondaryContainer = Color(0xFFE0F2FE)
val HudaAccent = Color(0xFF09090B)
val HudaBackground = Color(0xFFF4F4F5)
val HudaSurface = Color(0xFFFFFFFF)
val HudaSurfaceLow = Color(0xFFF4F4F5)
val HudaSurfaceLowest = Color(0xFFFFFFFF)
val HudaSurfaceHigh = Color(0xFFE4E4E7)
val HudaSurfaceHighest = Color(0xFFD4D4D8)
val HudaOutline = Color(0xFF71717A)
val HudaOutlineVariant = Color(0xFFE4E4E7)
val HudaOnSurface = Color(0xFF09090B)
val HudaOnSurfaceVariant = Color(0xFF71717A)
val HudaError = Color(0xFFEF4444)
val HudaWarm = Color(0xFF09090B)

val HudaDarkBackground = Color(0xFF09090B)
val HudaDarkSurface = Color(0xFF18181B)
val HudaDarkSurfaceLow = Color(0xFF09090B)
val HudaDarkSurfaceLowest = Color(0xFF18181B)
val HudaDarkSurfaceHigh = Color(0xFF27272A)
val HudaDarkSurfaceHighest = Color(0xFF3F3F46)
val HudaDarkOnSurface = Color(0xFFFAFAFA)
val HudaDarkOnSurfaceVariant = Color(0xFFA1A1AA)

private val LightColorScheme = lightColorScheme(
    primary = HudaPrimary,
    onPrimary = Color.White,
    primaryContainer = HudaPrimaryContainer,
    onPrimaryContainer = Color.White,
    secondary = HudaSecondary,
    onSecondary = Color.White,
    secondaryContainer = HudaSecondaryContainer,
    onSecondaryContainer = Color(0xFF0369A1),
    tertiary = HudaWarm,
    onTertiary = Color.White,
    background = HudaBackground,
    onBackground = HudaOnSurface,
    surface = HudaSurface,
    onSurface = HudaOnSurface,
    surfaceVariant = HudaSurfaceHighest,
    onSurfaceVariant = HudaOnSurfaceVariant,
    surfaceTint = HudaPrimary,
    outline = HudaOutline,
    outlineVariant = HudaOutlineVariant,
    scrim = Color.Black.copy(alpha = 0.6f),
    error = HudaError,
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF991B1B),
    inverseSurface = Color(0xFF27272A),
    inverseOnSurface = Color(0xFFFAFAFA),
    inversePrimary = HudaPrimaryFixedDim
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF38BDF8),
    onPrimary = Color(0xFF0369A1),
    primaryContainer = Color(0xFF18181B),
    onPrimaryContainer = Color(0xFFE0F2FE),
    secondary = Color(0xFFFAFAFA),
    onSecondary = Color(0xFF18181B),
    secondaryContainer = Color(0xFF27272A),
    onSecondaryContainer = Color(0xFFFAFAFA),
    tertiary = Color(0xFFFAFAFA),
    onTertiary = Color(0xFF18181B),
    tertiaryContainer = Color(0xFF27272A),
    onTertiaryContainer = Color(0xFFFAFAFA),
    background = HudaDarkBackground,
    onBackground = HudaDarkOnSurface,
    surface = HudaDarkSurface,
    onSurface = HudaDarkOnSurface,
    surfaceVariant = HudaDarkSurfaceHighest,
    onSurfaceVariant = HudaDarkOnSurfaceVariant,
    surfaceTint = Color(0xFF38BDF8),
    outline = Color(0xFF52525B),
    outlineVariant = Color(0xFF27272A),
    error = Color(0xFFF87171),
    onError = Color(0xFF7F1D1D),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFCA5A5),
    inverseSurface = Color(0xFFFAFAFA),
    inverseOnSurface = Color(0xFF09090B),
    inversePrimary = HudaPrimary
)

@Composable
fun HudaAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val baseDensity = androidx.compose.ui.platform.LocalDensity.current
    val cappedDensity = androidx.compose.ui.unit.Density(
        density = baseDensity.density,
        fontScale = baseDensity.fontScale.coerceIn(0.85f, 1.3f)
    )

    androidx.compose.runtime.CompositionLocalProvider(
        androidx.compose.ui.platform.LocalDensity provides cappedDensity
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = HudaTypography,
            content = content
        )
    }
}

@Composable
fun hudaBackgroundBrush(): Brush {
    val colors = MaterialTheme.colorScheme
    return Brush.linearGradient(
        colors = listOf(
            colors.background,
            colors.background,
            colors.background
        )
    )
}

@Composable
fun hudaHeroBrush(): Brush {
    val colors = MaterialTheme.colorScheme
    return Brush.linearGradient(
        colors = listOf(
            colors.primaryContainer,
            colors.primaryContainer,
            colors.primaryContainer
        )
    )
}
