package com.example.annoyance_diary.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.annoyance_diary.presentation.screen.add.AddScreen
import com.example.annoyance_diary.presentation.screen.main.MainScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()
    val startDestination = Route.ADD

    NavHost(navController, startDestination){
        composable(Route.MAIN){MainScreen(navController)}
        composable(Route.ADD){ AddScreen(navController) }
    }
}

object Route{
    const val MAIN = "main"
    const val ADD = "add"
}