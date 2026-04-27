package com.prestigemart.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

val AppLightColorScheme = lightColorScheme(

    primary = ForestGreen,
    onPrimary = OnForestGreen,
    primaryContainer = ForestGreenContainer,
    onPrimaryContainer = OnForestGreenContainer,

    secondary = SageGreen,
    onSecondary = OnSageGreen,
    secondaryContainer = SageGreenContainer,
    onSecondaryContainer = OnSageGreenContainer,

    tertiary = RichGold,
    onTertiary = OnRichGold,
    tertiaryContainer = RichGoldContainer,
    onTertiaryContainer = OnRichGoldContainer,

    background = WarmCream,
    onBackground = OnBackgroundDark,

    surface = SurfaceWhite,
    onSurface = OnBackgroundDark,

    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariantGreen,

    outline = OutlineGreen,

    error = ErrorRed,
    onError = OnError,
    errorContainer = ErrorContainer,
    onErrorContainer = OnErrorContainer
)

@Composable
fun PSTMAppTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = AppLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
