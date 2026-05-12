package com.tecfort.quranlight.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "surahs")
data class Surah(
    @PrimaryKey
    @ColumnInfo(name = "serial")
    val serial: Int,

    @ColumnInfo(name = "name")
    val name: String?,

    @ColumnInfo(name = "total_ayah")
    val totalAyah: Int?,

    @ColumnInfo(name = "name_en")
    val nameEn: String?,

    @ColumnInfo(name = "name_bn")
    val nameBn: String?,

    @ColumnInfo(name = "meaning")
    val meaning: String?,

    @ColumnInfo(name = "meaning_bn")
    val meaningBn: String?,

    @ColumnInfo(name = "type")
    val type: String?
)
