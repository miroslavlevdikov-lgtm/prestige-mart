package com.prestigemart.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

val AppLightColorScheme = lightColorScheme(

    primary = LavenderBlue,
    onPrimary = OnLavenderBlue,
    primaryContainer = DeepBlueContainer,
    onPrimaryContainer = OnDeepBlueContainer,

    secondary = SlateBlue,
    onSecondary = OnSlateBlue,
    secondaryContainer = SlateBlueContainer,
    onSecondaryContainer = OnSlateBlueContainer,

    tertiary = DeepPurple,
    onTertiary = OnDeepPurple,
    tertiaryContainer = SkyBlueContainer,
    onTertiaryContainer = OnSkyBlueContainer,

    background = LightBackground,
    onBackground = OnBackgroundDark,

    surface = SurfaceWhite,
    onSurface = OnBackgroundDark,

    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = SlateBlue,

    outline = OutlineGray,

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