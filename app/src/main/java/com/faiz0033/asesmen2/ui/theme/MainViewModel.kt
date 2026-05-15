package com.faiz0033.asesmen2.ui.theme

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.faiz0033.asesmen2.data.JadwalKuliahDb
import com.faiz0033.asesmen2.model.JadwalKuliah
import com.faiz0033.asesmen2.util.SettingsDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = JadwalKuliahDb.getInstance(application).dao
    private val settings = SettingsDataStore(application)

    val data: StateFlow<List<JadwalKuliah>> =
        dao.getSemuaJadwal()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000L),
                emptyList()
            )

    val deletedData: StateFlow<List<JadwalKuliah>> =
        dao.getDeletedJadwal()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000L),
                emptyList()
            )

    val isGridLayout: StateFlow<Boolean> =
        settings.layoutFlow
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000L),
                false
            )

    val isDarkMode: StateFlow<Boolean> =
        settings.darkModeFlow
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000L),
                false
            )

    fun setGridLayout(isGrid: Boolean) {
        viewModelScope.launch {
            settings.saveLayoutSetting(isGrid)
        }
    }

    fun setDarkMode(isDark: Boolean) {
        viewModelScope.launch {
            settings.saveDarkModeSetting(isDark)
        }
    }

    fun simpanData(
        namaMatakuliah: String,
        hari: String,
        jam: String,
        tanggal: String
    ) {

        val item = JadwalKuliah(
            namaMatakuliah = namaMatakuliah,
            hari = hari,
            jam = jam,
            tanggal = tanggal
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(item)
        }
    }

    fun updateData(
        id: Int,
        namaMatakuliah: String,
        hari: String,
        jam: String,
        tanggal: String
    ) {

        val item = JadwalKuliah(
            id = id,
            namaMatakuliah = namaMatakuliah,
            hari = hari,
            jam = jam,
            tanggal = tanggal
        )

        viewModelScope.launch(Dispatchers.IO) {
            dao.update(item)
        }
    }

    fun hapusData(item: JadwalKuliah) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.softDelete(item.id)
        }
    }

    fun pulihkanData(item: JadwalKuliah) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.restore(item.id)
        }
    }

    fun hapusPermanent(item: JadwalKuliah) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deletePermanent(item.id)
        }
    }
}