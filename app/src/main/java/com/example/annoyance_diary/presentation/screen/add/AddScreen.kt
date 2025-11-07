package com.example.annoyance_diary.presentation.screen.add

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import org.koin.androidx.compose.koinViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AddScreen(navController: NavController, viewModel: AddViewModel = koinViewModel()) {
    var text by remember { mutableStateOf("") }
    val date = remember {
        SimpleDateFormat("dd.MM", Locale.getDefault()).format(Date(System.currentTimeMillis()))
    }

    val brightColors = listOf(
        Color(0xFFFF1744), // красный
        Color(0xFFFF9100), // оранжевый
        Color(0xFF009B09), // зелёный
        Color(0xFF0090FF), // голубой
        Color(0xFF2979FF), // синий
        Color(0xFFD500F9), // фиолетовый
        Color(0xFFFF4081)  // розовый
    )
    val currentColor by remember { mutableStateOf(brightColors.random()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                .background(color = currentColor)
                .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding())
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            Text(
                text = date,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            label = { Text("Что бесит сегодня") },
            shape = RoundedCornerShape(12.dp),
        )
    }
}
