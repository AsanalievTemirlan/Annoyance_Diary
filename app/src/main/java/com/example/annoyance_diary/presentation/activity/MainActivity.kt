package com.example.annoyance_diary.presentation.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.annoyance_diary.presentation.navigation.AppNavHost
import com.example.annoyance_diary.presentation.ui.theme.AnnoyanceDiaryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnnoyanceDiaryTheme {
                AppNavHost()
            }
        }
    }
}