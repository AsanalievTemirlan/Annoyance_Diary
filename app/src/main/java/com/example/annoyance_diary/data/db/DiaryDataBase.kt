package com.example.annoyance_diary.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.annoyance_diary.data.dao.DiaryDao
import com.example.annoyance_diary.data.entity.TextEntity

@Database(entities = [TextEntity::class], version = 1)
abstract class DiaryDataBase: RoomDatabase(){
    abstract fun dao(): DiaryDao
}