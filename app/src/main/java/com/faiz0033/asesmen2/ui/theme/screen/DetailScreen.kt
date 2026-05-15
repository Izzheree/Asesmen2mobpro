package com.faiz0033.asesmen2.ui.theme.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.faiz0033.asesmen2.model.JadwalKuliah
import com.faiz0033.asesmen2.ui.theme.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavHostController,
    id: Int = -1,
    viewModel: MainViewModel = viewModel()
) {
    val context = LocalContext.current
    val data by viewModel.data.collectAsState()
    val existing = data.find { it.id == id }

    var namaMatakuliah by remember { mutableStateOf("") }
    var hari by remember { mutableStateOf("") }
    var jam by remember { mutableStateOf("") }
    var tanggal by remember { mutableStateOf("") }

    var showMenu by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(existing) {
        existing?.let {
            namaMatakuliah = it.namaMatakuliah
            hari = it.hari
            jam = it.jam
            tanggal = it.tanggal
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Konfirmasi") },
            text = { Text("Hapus jadwal ini?") },
            confirmButton = {
                TextButton(onClick = {
                    existing?.let { viewModel.hapusData(it) }
                    showDialog = false
                    navController.popBackStack()
                }) {
                    Text("Hapus", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (id == -1) "Tambah Jadwal" else "Ubah Jadwal") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    if (id != -1) {
                        Box {
                            IconButton(onClick = { showMenu = true }) {
                                Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                            }
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Hapus") },
                                    onClick = {
                                        showMenu = false
                                        showDialog = true
                                    }
                                )
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = namaMatakuliah,
                onValueChange = { namaMatakuliah = it },
                label = { Text("Nama Matakuliah") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = hari,
                onValueChange = { hari = it },
                label = { Text("Hari") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = jam,
                onValueChange = { jam = it },
                label = { Text("Jam (contoh: 08.00 - 10.00)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = tanggal,
                onValueChange = { tanggal = it },
                label = { Text("Tanggal (contoh: 20 Mei 2026)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Button(
                onClick = {
                    if (namaMatakuliah.isEmpty() || hari.isEmpty() || jam.isEmpty() || tanggal.isEmpty()) {
                        Toast.makeText(context, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                    } else {
                        if (id == -1) {
                            viewModel.simpanData(namaMatakuliah, hari, jam, tanggal)
                        } else {
                            viewModel.updateData(id, namaMatakuliah, hari, jam, tanggal)
                        }
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Simpan")
            }
        }
    }
}