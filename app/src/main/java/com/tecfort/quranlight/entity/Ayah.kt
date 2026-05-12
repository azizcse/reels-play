package com.tecfort.quranlight.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "ayah")
data class Ayah(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: Int?,

    @ColumnInfo(name = "surah_id")
    val surahId: Int?,

    @ColumnInfo(name = "ayah_id")
    val ayahId: Int?,

    @ColumnInfo(name = "qcf")
    val arabicText: String?,

    @ColumnInfo(name = "tr_bn")
    val translation: String?,

    // Additional columns in your database
    @ColumnInfo(name = "tr_en")
    val translationEn: String? = null,

    @ColumnInfo(name = "clean")
    val clean: String? = null,

    @ColumnInfo(name = "fonts")
    val fonts: String? = null,

    @ColumnInfo(name = "page")
    val page: Int? = null,

    @ColumnInfo(name = "juz")
    val juz: Int? = null,

    @ColumnInfo(name = "hijb")
    val hijb: String? = null,

    @ColumnInfo(name = "tafsir_fmazid")
    val tafsirFmazid: Int? = null,

    @ColumnInfo(name = "tafsir_kathir")
    val tafsirKathir: Int? = null,

    @ColumnInfo(name = "tafsir_kathir_mujibor")
    val tafsirKathirMujibor: Int? = null
)
