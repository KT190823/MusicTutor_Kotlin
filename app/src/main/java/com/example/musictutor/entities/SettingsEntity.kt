package com.example.musictutor.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey val id: Int = 1, // Luôn có 1 bản ghi duy nhất

    @ColumnInfo(name = "saved_treble_notes")
    val savedTrebleNotes: String,

    @ColumnInfo(name = "saved_alto_notes")
    val savedAltoNotes: String,

    @ColumnInfo(name = "saved_bass_notes")
    val savedBassNotes: String,

    @ColumnInfo(name = "sharp_and_flat")
    val sharpAndFlat: Boolean,

    @ColumnInfo(name = "duration_spinner")
    val durationSpinner: Int,

    @ColumnInfo(name = "note_names_spinner")
    val noteNamesSpinner: Int,

    @ColumnInfo(name = "treble_min")
    val trebleMin: Float,

    @ColumnInfo(name = "treble_max")
    val trebleMax: Float,

    @ColumnInfo(name = "alto_min")
    val altoMin: Float,

    @ColumnInfo(name = "alto_max")
    val altoMax: Float,

    @ColumnInfo(name = "bass_min")
    val bassMin: Float,

    @ColumnInfo(name = "bass_max")
    val bassMax: Float
)
