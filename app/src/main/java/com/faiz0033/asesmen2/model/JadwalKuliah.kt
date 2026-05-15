package com.faiz0033.asesmen2.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jadwal_kuliah")
data class JadwalKuliah(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaMatakuliah: String,
    val hari: String,
    val jam: String,
    val tanggal: String,
    val isDeleted: Boolean = false
)