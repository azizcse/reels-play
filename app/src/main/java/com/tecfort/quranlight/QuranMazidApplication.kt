package com.tecfort.quranlight

import android.app.Application
import com.tecfort.quranlight.db.BookmarkDatabase
import com.tecfort.quranlight.db.PreferencesManager
import com.tecfort.quranlight.db.QuranDatabase
import com.tecfort.quranlight.repo.BookmarkRepository
import com.tecfort.quranlight.repo.QuranRepository
import com.tecfort.quranlight.viewmodel.ViewModelFactory

class QuranMazidApplication : Application() {

    private val quranDatabase by lazy { QuranDatabase.getInstance(this) }
    private val bookmarkDatabase by lazy { BookmarkDatabase.getInstance(this) }

    val quranRepository by lazy { QuranRepository(quranDatabase.quranDao()) }
    val bookmarkRepository by lazy { BookmarkRepository(bookmarkDatabase.bookmarkDao()) }
    val preferencesManager by lazy { PreferencesManager(this) }

    val viewModelFactory by lazy {
        ViewModelFactory(
            quranRepository = quranRepository,
            bookmarkRepository = bookmarkRepository,
            preferencesManager = preferencesManager
        )
    }

    override fun onCreate() {
        super.onCreate()
    }
}