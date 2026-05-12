package com.tecfort.quranlight.repo

import com.tecfort.quranlight.dao.BookmarkDao
import com.tecfort.quranlight.entity.Bookmark
import kotlinx.coroutines.flow.Flow

class BookmarkRepository(private val bookmarkDao: BookmarkDao) {

    fun getAllBookmarks(): Flow<List<Bookmark>> = bookmarkDao.getAllBookmarks()

    suspend fun isBookmarked(surahId: Int, ayahId: Int): Boolean =
        bookmarkDao.isBookmarked(surahId, ayahId)

    suspend fun addBookmark(bookmark: Bookmark) = bookmarkDao.insertBookmark(bookmark)

    suspend fun removeBookmark(surahId: Int, ayahId: Int) =
        bookmarkDao.deleteBookmarkByIds(surahId, ayahId)

    suspend fun removeBookmark(bookmark: Bookmark) = bookmarkDao.deleteBookmark(bookmark)
}