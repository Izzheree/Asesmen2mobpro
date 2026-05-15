package com.faiz0033.asesmen2


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.faiz0033.asesmen2.navigation.SetupNavGraph
import com.faiz0033.asesmen2.ui.theme.MainViewModel
import com.faiz0033.asesmen2.ui.theme.Asesmen2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsState()
            Asesmen2Theme(darkTheme = isDarkMode) {
                SetupNavGraph()
            }
        }
    }
}