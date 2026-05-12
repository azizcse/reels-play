package com.tecfort.quranlight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecfort.quranlight.entity.Ayah
import com.tecfort.quranlight.entity.Bookmark
import com.tecfort.quranlight.entity.Surah
import com.tecfort.quranlight.repo.BookmarkRepository
import com.tecfort.quranlight.repo.QuranRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SurahDetailViewModel(
    private val quranRepository: QuranRepository,
    private val bookmarkRepository: BookmarkRepository
) : ViewModel() {

    private val _surah = MutableStateFlow<Surah?>(null)
    val surah: StateFlow<Surah?> = _surah.asStateFlow()

    private val _ayahs = MutableStateFlow<List<Ayah>>(emptyList())
    val ayahs: StateFlow<List<Ayah>> = _ayahs.asStateFlow()

    private val _bookmarkedAyahs = MutableStateFlow<Set<Int>>(emptySet())
    val bookmarkedAyahs: StateFlow<Set<Int>> = _bookmarkedAyahs.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadSurah(surahId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true

                // Load surah details
                _surah.value = quranRepository.getSurahById(surahId)

                // Load ayahs
                quranRepository.getAyahsBySurahId(surahId).collect { ayahList ->
                    _ayahs.value = ayahList

                    // Check bookmarks for all ayahs
                    val bookmarked = mutableSetOf<Int>()
                    ayahList.forEach { ayah ->
                        if (bookmarkRepository.isBookmarked(surahId, ayah.ayahId?:0)) {
                            bookmarked.add(ayah.ayahId?:0)
                        }
                    }
                    _bookmarkedAyahs.value = bookmarked

                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _isLoading.value = false
                e.printStackTrace()
            }
        }
    }

    fun toggleBookmark(ayah: Ayah) {
        viewModelScope.launch {
            try {
                val surahData = _surah.value ?: return@launch
                val isCurrentlyBookmarked = _bookmarkedAyahs.value.contains(ayah.ayahId)

                if (isCurrentlyBookmarked) {
                    bookmarkRepository.removeBookmark(ayah.surahId?:0, ayah.ayahId?:0)
                    _bookmarkedAyahs.value = _bookmarkedAyahs.value - (ayah.ayahId?:0)
                } else {
                    val bookmark = Bookmark(
                        surahId = ayah.surahId?:0,
                        ayahId = ayah.ayahId?:0,
                        surahName = "${surahData.nameBn} - ${surahData.nameEn}",
                        arabicText = ayah.arabicText?:"",
                        translation = ayah.translationEn?:""
                    )
                    bookmarkRepository.addBookmark(bookmark)
                    _bookmarkedAyahs.value = _bookmarkedAyahs.value + (ayah.ayahId?:0)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun isAyahBookmarked(ayahId: Int): Boolean {
        return _bookmarkedAyahs.value.contains(ayahId)
    }
}