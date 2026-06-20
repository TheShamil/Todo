package com.example.todoapp.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.example.data.dao.TaskDao
import com.example.data.database.AppDatabase
import com.example.data.repository.task.TaskRepositoryImpl
import com.example.data.repository.theme.ThemeRepositoryImpl
import com.example.data.storage.task.TaskStorage
import com.example.data.storage.task.database.DatabaseTaskStorage
import com.example.data.storage.theme.ThemeStorage
import com.example.data.storage.theme.preferences.PreferencesThemeStorage
import com.example.domain.repository.TaskRepository
import com.example.domain.repository.ThemeRepository
import org.koin.dsl.module

fun provideDataBase(context: Context): AppDatabase =
    Room.databaseBuilder(
        context = context,
        klass = AppDatabase::class.java,
        name = "app_database"
    ).build()

fun provideTaskDao(appDatabase: AppDatabase): TaskDao = appDatabase.taskDao()

fun providePreferencesDataStore(context: Context): DataStore<Preferences> =
    PreferenceDataStoreFactory.create(produceFile = {
        context.preferencesDataStoreFile(name = "preferences")
    })

val dataModule = module {
    single<AppDatabase> { provideDataBase(context = get()) }

    single<TaskDao> { provideTaskDao(appDatabase = get()) }

    single<TaskStorage> { DatabaseTaskStorage(taskDao = get()) }

    single<TaskRepository> { TaskRepositoryImpl(taskStorage = get()) }

    single<DataStore<Preferences>> { providePreferencesDataStore(context = get()) }

    single<ThemeStorage> { PreferencesThemeStorage(preferencesDataStore = get()) }

    single<ThemeRepository> { ThemeRepositoryImpl(themeStorage = get()) }
}