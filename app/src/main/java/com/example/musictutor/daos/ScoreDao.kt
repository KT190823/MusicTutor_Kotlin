package com.example.musictutor.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.musictutor.entities.ScoreEntity

@Dao
interface ScoreDao {
    @Insert
    suspend fun insert(score: ScoreEntity)

    @Query("SELECT * FROM scores ORDER BY date DESC")
    fun getAllScores(): List<ScoreEntity>

    @Insert
    suspend fun insertScore(vararg score: ScoreEntity)
}
