package com.example.annoyance_diary.core

import androidx.room.Room
import com.example.annoyance_diary.data.db.DiaryDataBase
import com.example.annoyance_diary.data.repository.DiaryRepository
import com.example.annoyance_diary.presentation.screen.add.AddViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            DiaryDataBase::class.java,
            "database"
        ).fallbackToDestructiveMigration(false)
            .build()
    }

    single { get<DiaryDataBase>().dao() }

    single{ DiaryRepository(get()) }

//    single { ВашUseCase(get()) }
    viewModel { AddViewModel(get()) }
}