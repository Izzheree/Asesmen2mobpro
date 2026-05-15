package com.faiz0033.asesmen2.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.faiz0033.asesmen2.model.JadwalKuliah

@Dao
interface JadwalKuliahDao {

    @Query("SELECT * FROM jadwal_kuliah WHERE isDeleted = 0")
    fun getSemuaJadwal(): Flow<List<JadwalKuliah>>

    @Query("SELECT * FROM jadwal_kuliah WHERE isDeleted = 1")
    fun getDeletedJadwal(): Flow<List<JadwalKuliah>>

    @Insert
    suspend fun insert(item: JadwalKuliah)

    @Update
    suspend fun update(item: JadwalKuliah)

    @Query("UPDATE jadwal_kuliah SET isDeleted = 1 WHERE id = :id")
    suspend fun softDelete(id: Int)

    @Query("UPDATE jadwal_kuliah SET isDeleted = 0 WHERE id = :id")
    suspend fun restore(id: Int)

    @Query("DELETE FROM jadwal_kuliah WHERE id = :id")
    suspend fun deletePermanent(id: Int)
}