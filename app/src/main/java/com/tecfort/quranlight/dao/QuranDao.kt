package com.tecfort.quranlight.dao

import androidx.room.Dao
import androidx.room.Query
import com.tecfort.quranlight.entity.Ayah
import com.tecfort.quranlight.entity.Surah
import kotlinx.coroutines.flow.Flow

@Dao
interface QuranDao {

    @Query("SELECT * FROM surahs ORDER BY serial ASC")
    fun getAllSurahs(): Flow<List<Surah>>

    @Query("SELECT * FROM surahs WHERE serial = :surahId")
    suspend fun getSurahById(surahId: Int): Surah?

    @Query("SELECT * FROM ayah WHERE surah_id = :surahId ORDER BY ayah_id ASC")
    fun getAyahsBySurahId(surahId: Int): Flow<List<Ayah>>

    @Query("SELECT * FROM ayah WHERE surah_id = :surahId AND ayah_id = :ayahId LIMIT 1")
    suspend fun getAyah(surahId: Int, ayahId: Int): Ayah?
}