package com.tecfort.quranlight.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecfort.quranlight.entity.Surah
import com.tecfort.quranlight.repo.QuranRepository
import com.tecfort.quranlight.util.ReelItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val quranRepository: QuranRepository
) : ViewModel() {

    private val _surahs = MutableStateFlow<List<Surah>>(emptyList())
    val surahs: StateFlow<List<Surah>> = _surahs.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _reelsList = MutableStateFlow<List<ReelItem>>(emptyList())

    // 2. Public immutable state flow for the UI
    val reelsList: StateFlow<List<ReelItem>> = _reelsList.asStateFlow()

    init {
        loadReels()
    }

    private fun loadReels() {
        // Simulating data fetch (e.g., from an API or Repository)
        _isLoading.value = false
        _reelsList.value = listOf(
            ReelItem(
                type = "menu",
                branchId = 59,
                menuId = 123,
                nm = "Grilled Delights",
                img = "https://24mcq.com/public/foodi/bites_1.png",
                vid = "https://24mcq.com/public/foodi/bites_1.mp4",
                dur = 10
            ),
            ReelItem(
                type = "product",
                branchId = 59,
                menuId = 123,
                nm = "Curry Special",
                img = "https://24mcq.com/public/foodi/bites_2.png",
                vid = "https://24mcq.com/public/foodi/bites_2.mp4",
                dur = 5
            ),
            ReelItem(
                type = "restaurant",
                branchId = 59,
                menuId = 123,
                nm = "DimSum Town - Baridhara",
                img = "https://24mcq.com/public/foodi/bites_3.png",
                vid = "https://24mcq.com/public/foodi/bites_3.mp4",
                dur = 3
            ),
            ReelItem(
                type = "shop",
                branchId = 812,
                menuId = 123,
                nm = "Curry Special",
                img = "https://24mcq.com/public/foodi/bites_4.png",
                vid = "https://24mcq.com/public/foodi/bites_4.mp4",
                dur = 2
            ),
            ReelItem(
                type = "menu",
                branchId = 59,
                menuId = 123,
                nm = "Fried Chicken",
                img = "https://24mcq.com/public/foodi/bites_5.png",
                vid = "https://24mcq.com/public/foodi/bites_5.mp4",
                dur = 5
            )
        )
    }
}
