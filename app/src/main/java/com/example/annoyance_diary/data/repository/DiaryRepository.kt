package com.example.annoyance_diary.data.repository

import com.example.annoyance_diary.data.dao.DiaryDao
import com.example.annoyance_diary.data.entity.TextEntity
import kotlinx.coroutines.flow.Flow

class DiaryRepository(private val dao: DiaryDao) {

    fun getAll(): Flow<List<TextEntity>> = dao.getAll()
    suspend fun add(model: TextEntity) = dao.add(model)
}