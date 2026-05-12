package com.tecfort.quranlight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tecfort.quranlight.db.PreferencesManager
import com.tecfort.quranlight.repo.BookmarkRepository
import com.tecfort.quranlight.repo.QuranRepository

class ViewModelFactory(
    private val quranRepository: QuranRepository,
    private val bookmarkRepository: BookmarkRepository,
    private val preferencesManager: PreferencesManager
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> {
                HomeViewModel(quranRepository) as T
            }
            modelClass.isAssignableFrom(SurahDetailViewModel::class.java) -> {
                SurahDetailViewModel(quranRepository, bookmarkRepository) as T
            }
            modelClass.isAssignableFrom(BookmarkViewModel::class.java) -> {
                BookmarkViewModel(bookmarkRepository) as T
            }
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(preferencesManager) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
