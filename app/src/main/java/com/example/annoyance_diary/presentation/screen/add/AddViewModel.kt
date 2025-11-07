package com.example.annoyance_diary.presentation.screen.add

import androidx.lifecycle.ViewModel
import com.example.annoyance_diary.data.entity.TextEntity
import com.example.annoyance_diary.data.repository.DiaryRepository

class AddViewModel(private val repository: DiaryRepository): ViewModel() {

    suspend fun add(model: TextEntity) = repository.add(model)

}