package com.tecfort.quranlight.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.tecfort.quranlight.util.AppTheme


@Composable
fun QuranMazidTheme(
    appTheme: AppTheme = AppTheme.GREEN,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> getDarkColorScheme(appTheme)
        else -> getLightColorScheme(appTheme)
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

private fun getLightColorScheme(theme: AppTheme) = when (theme) {
    AppTheme.GREEN -> lightColorScheme(
        primary = GreenPrimary,
        onPrimary = OnPrimaryLight,
        primaryContainer = GreenAccent,
        secondary = GreenSecondary,
        onSecondary = OnSecondaryLight,
        background = GreenBackground,
        onBackground = OnBackgroundLight,
        surface = GreenSurface,
        onSurface = OnSurfaceLight,
        error = ErrorLight
    )
    AppTheme.BLUE -> lightColorScheme(
        primary = BluePrimary,
        onPrimary = OnPrimaryLight,
        primaryContainer = BlueAccent,
        secondary = BlueSecondary,
        onSecondary = OnSecondaryLight,
        background = BlueBackground,
        onBackground = OnBackgroundLight,
        surface = BlueSurface,
        onSurface = OnSurfaceLight,
        error = ErrorLight
    )
    AppTheme.PURPLE -> lightColorScheme(
        primary = PurplePrimary,
        onPrimary = OnPrimaryLight,
        primaryContainer = PurpleAccent,
        secondary = PurpleSecondary,
        onSecondary = OnSecondaryLight,
        background = PurpleBackground,
        onBackground = OnBackgroundLight,
        surface = PurpleSurface,
        onSurface = OnSurfaceLight,
        error = ErrorLight
    )
    AppTheme.TEAL -> lightColorScheme(
        primary = TealPrimary,
        onPrimary = OnPrimaryLight,
        primaryContainer = TealAccent,
        secondary = TealSecondary,
        onSecondary = OnSecondaryLight,
        background = TealBackground,
        onBackground = OnBackgroundLight,
        surface = TealSurface,
        onSurface = OnSurfaceLight,
        error = ErrorLight
    )
    AppTheme.ORANGE -> lightColorScheme(
        primary = OrangePrimary,
        onPrimary = OnPrimaryLight,
        primaryContainer = OrangeAccent,
        secondary = OrangeSecondary,
        onSecondary = OnSecondaryLight,
        background = OrangeBackground,
        onBackground = OnBackgroundLight,
        surface = OrangeSurface,
        onSurface = OnSurfaceLight,
        error = ErrorLight
    )
}

private fun getDarkColorScheme(theme: AppTheme) = darkColorScheme(
    primary = when (theme) {
        AppTheme.GREEN -> GreenSecondary
        AppTheme.BLUE -> BlueSecondary
        AppTheme.PURPLE -> PurpleSecondary
        AppTheme.TEAL -> TealSecondary
        AppTheme.ORANGE -> OrangeSecondary
    },
    onPrimary = Color.Black,
    primaryContainer = when (theme) {
        AppTheme.GREEN -> GreenPrimaryVariant
        AppTheme.BLUE -> BluePrimaryVariant
        AppTheme.PURPLE -> PurplePrimaryVariant
        AppTheme.TEAL -> TealPrimaryVariant
        AppTheme.ORANGE -> OrangePrimaryVariant
    },
    secondary = when (theme) {
        AppTheme.GREEN -> GreenAccent
        AppTheme.BLUE -> BlueAccent
        AppTheme.PURPLE -> PurpleAccent
        AppTheme.TEAL -> TealAccent
        AppTheme.ORANGE -> OrangeAccent
    },
    background = DarkBackground,
    onBackground = OnDarkBackground,
    surface = DarkSurface,
    onSurface = OnDarkSurface,
    error = ErrorLight
)
