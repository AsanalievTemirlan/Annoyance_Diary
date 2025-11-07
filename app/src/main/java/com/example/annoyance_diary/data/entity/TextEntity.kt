package com.example.annoyance_diary.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "text")
data class TextEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val text: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val color: Int
)