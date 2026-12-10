package app.huda.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

private val ColorScheme.isLightPalette: Boolean
    get() = background.luminance() > 0.5f

val ColorScheme.surfaceContainerLowest: Color
    get() = if (isLightPalette) HudaSurfaceLowest else HudaDarkBackground

val ColorScheme.surfaceContainerLow: Color
    get() = if (isLightPalette) HudaSurfaceLow else HudaDarkSurfaceLow

val ColorScheme.surfaceContainer: Color
    get() = if (isLightPalette) Color(0xFFF4F4F5) else Color(0xFF18181B)

val ColorScheme.surfaceContainerHigh: Color
    get() = if (isLightPalette) HudaSurfaceHigh else HudaDarkSurfaceHigh

val ColorScheme.surfaceContainerHighest: Color
    get() = if (isLightPalette) HudaSurfaceHighest else HudaDarkSurfaceHighest
