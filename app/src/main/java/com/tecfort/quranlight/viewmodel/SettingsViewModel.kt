package com.tecfort.quranlight.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecfort.quranlight.db.PreferencesManager
import com.tecfort.quranlight.util.AppLanguage
import com.tecfort.quranlight.util.AppTheme
import com.tecfort.quranlight.util.FontSize
import com.tecfort.quranlight.util.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    val userPreferences: StateFlow<UserPreferences> = preferencesManager.userPreferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    fun updateTheme(theme: AppTheme) {
        viewModelScope.launch {
            preferencesManager.updateTheme(theme)
        }
    }

    fun updateFontSize(fontSize: FontSize) {
        viewModelScope.launch {
            preferencesManager.updateFontSize(fontSize)
        }
    }

    fun updateLanguage(language: AppLanguage) {
        viewModelScope.launch {
            preferencesManager.updateLanguage(language)
        }
    }
}