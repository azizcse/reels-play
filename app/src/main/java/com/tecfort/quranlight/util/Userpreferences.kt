package com.tecfort.quranlight.util

data class UserPreferences(
    val theme: AppTheme = AppTheme.GREEN,
    val fontSize: FontSize = FontSize.MEDIUM,
    val language: AppLanguage = AppLanguage.ENGLISH
)

enum class AppTheme {
    GREEN,
    BLUE,
    PURPLE,
    TEAL,
    ORANGE
}

enum class FontSize(val scale: Float) {
    SMALL(0.85f),
    MEDIUM(1.0f),
    LARGE(1.15f),
    EXTRA_LARGE(1.3f)
}

enum class AppLanguage {
    ENGLISH,
    BENGALI
}