package com.example.musictutor.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.musictutor.entities.NotesListEntity

@Dao
interface NotesListDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotes(notesList: NotesListEntity) // Đổi thành NotesListEntity

    @Query("SELECT * FROM notes_list")
    suspend fun getAllNotes(): List<NotesListEntity> // Đổi thành NotesListEntity

    @Query("SELECT * FROM notes_list WHERE name LIKE :searchQuery")
    suspend fun searchNotes(searchQuery: String): List<NotesListEntity> // Đổi thành NotesListEntity

    @Insert
    suspend fun insertNotes(vararg notes: NotesListEntity)

    @Delete
    suspend fun deleteNotes(vararg notes: NotesListEntity)

}
