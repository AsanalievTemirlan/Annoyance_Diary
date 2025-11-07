package com.example.annoyance_diary.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.annoyance_diary.data.entity.TextEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DiaryDao {

    @Query("SELECT * FROM text")
    fun getAll(): Flow<List<TextEntity>>

    @Upsert
    suspend fun add(model: TextEntity)
}