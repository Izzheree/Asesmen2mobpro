package com.faiz0033.asesmen2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.faiz0033.asesmen2.ui.theme.screen.MainScreen
import com.faiz0033.asesmen2.ui.theme.screen.DetailScreen
import com.faiz0033.asesmen2.ui.theme.screen.RecycleBinScreen

@Composable
fun SetupNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { MainScreen(navController) }
        composable("detail") { DetailScreen(navController) }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: -1
            DetailScreen(navController, id)
        }
        composable("recycle_bin") { RecycleBinScreen(navController) }
    }
}