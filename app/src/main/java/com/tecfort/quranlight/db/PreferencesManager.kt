package com.tecfort.quranlight.db

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.tecfort.quranlight.util.AppLanguage
import com.tecfort.quranlight.util.AppTheme
import com.tecfort.quranlight.util.FontSize
import com.tecfort.quranlight.util.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

// MUST be top-level
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class PreferencesManager(private val context: Context) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("app_theme")
        private val FONT_SIZE_KEY = stringPreferencesKey("font_size")
        private val LANGUAGE_KEY = stringPreferencesKey("app_language")
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.dataStore.data
        .map { preferences ->
            val theme = preferences[THEME_KEY]?.let {
                try {
                    AppTheme.valueOf(it)
                } catch (e: IllegalArgumentException) {
                    AppTheme.GREEN
                }
            } ?: AppTheme.GREEN

            val fontSize = preferences[FONT_SIZE_KEY]?.let {
                try {
                    FontSize.valueOf(it)
                } catch (e: IllegalArgumentException) {
                    FontSize.MEDIUM
                }
            } ?: FontSize.MEDIUM

            val language = preferences[LANGUAGE_KEY]?.let {
                try {
                    AppLanguage.valueOf(it)
                } catch (e: IllegalArgumentException) {
                    AppLanguage.ENGLISH
                }
            } ?: AppLanguage.ENGLISH

            UserPreferences(theme, fontSize, language)
        }

    suspend fun updateTheme(theme: AppTheme) {
        context.dataStore.edit { preferences ->
            preferences[THEME_KEY] = theme.name
        }
    }

    suspend fun updateFontSize(fontSize: FontSize) {
        context.dataStore.edit { preferences ->
            preferences[FONT_SIZE_KEY] = fontSize.name
        }
    }

    suspend fun updateLanguage(language: AppLanguage) {
        context.dataStore.edit { preferences ->
            preferences[LANGUAGE_KEY] = language.name
        }
    }
}
