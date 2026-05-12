package com.tecfort.quranlight.repo

import com.tecfort.quranlight.dao.QuranDao
import com.tecfort.quranlight.entity.Ayah
import com.tecfort.quranlight.entity.Surah
import kotlinx.coroutines.flow.Flow

class QuranRepository(private val quranDao: QuranDao) {

    fun getAllSurahs(): Flow<List<Surah>> = quranDao.getAllSurahs()

    suspend fun getSurahById(surahId: Int): Surah? = quranDao.getSurahById(surahId)

    fun getAyahsBySurahId(surahId: Int): Flow<List<Ayah>> = quranDao.getAyahsBySurahId(surahId)

    suspend fun getAyah(surahId: Int, ayahId: Int): Ayah? = quranDao.getAyah(surahId, ayahId)
}