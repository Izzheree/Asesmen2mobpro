package com.faiz0033.asesmen2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.faiz0033.asesmen2.model.JadwalKuliah

@Database(entities = [JadwalKuliah::class], version = 1, exportSchema = false)
abstract class JadwalKuliahDb : RoomDatabase() {
    abstract val dao: JadwalKuliahDao

    companion object {
        @Volatile
        private var INSTANCE: JadwalKuliahDb? = null

        fun getInstance(context: Context): JadwalKuliahDb {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        JadwalKuliahDb::class.java,
                        "jadwal_kuliah.db"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}