package com.example.musictutor.entities

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.musictutor.daos.NotesListDao
import com.example.musictutor.daos.ScoreDao
import com.example.musictutor.daos.SettingsDao

@Database(entities = [NotesListEntity::class, ScoreEntity::class, SettingsEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun notesListDao(): NotesListDao
    abstract fun settingsDao(): SettingsDao
    abstract fun scoreDao(): ScoreDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "music_tutor.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
