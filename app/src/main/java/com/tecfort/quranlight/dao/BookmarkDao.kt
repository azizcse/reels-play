package com.tecfort.quranlight.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.tecfort.quranlight.entity.Bookmark
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {

    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Query("SELECT * FROM bookmarks WHERE surah_id = :surahId AND ayah_id = :ayahId LIMIT 1")
    suspend fun getBookmark(surahId: Int, ayahId: Int): Bookmark?

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE surah_id = :surahId AND ayah_id = :ayahId)")
    suspend fun isBookmarked(surahId: Int, ayahId: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: Bookmark)

    @Delete
    suspend fun deleteBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE surah_id = :surahId AND ayah_id = :ayahId")
    suspend fun deleteBookmarkByIds(surahId: Int, ayahId: Int)
}