package com.example.musictutor.components

import android.app.Dialog
import android.os.Build
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.musictutor.R
import com.example.musictutor.daos.NotesListDao
import com.example.musictutor.entities.NotesListEntity

class SaveDialogFragment(
    private val initialIndexes: List<Int>,
    private val clef: String,
    private val dao: NotesListDao
) : DialogFragment() {

    private val trebleNotes = arrayOf(
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5", "D5", "E5", "F5", "G5", "A5", "B5",
        "C6", "D6", "E6", "F6", "G6", "A6"
    )

    private val altoNotes = arrayOf(
        "D2", "E2", "F2", "G2", "A2", "B2",
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5", "D5", "E5", "F5", "G5", "A5", "B5"
    )

    private val bassNotes = arrayOf(
        "E1", "F1", "G1", "A1", "B1",
        "C2", "D2", "E2", "F2", "G2", "A2", "B2",
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5"
    )

    private fun getNotesByClef(): Array<String> {
        return when (clef.lowercase()) {
            "treble" -> trebleNotes
            "alto" -> altoNotes
            "bass" -> bassNotes
            else -> trebleNotes // fallback
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_save_notes, null)

        val nameInput = view.findViewById<EditText>(R.id.name_input)
        val noteInput = view.findViewById<EditText>(R.id.note_input)

        val notesArray = getNotesByClef()

        // Chuyển index ban đầu thành tên nốt
        val initialNoteNames = initialIndexes.mapNotNull { index ->
            notesArray.getOrNull(index)
        }
        noteInput.setText(initialNoteNames.joinToString(","))

        builder.setView(view)
            .setTitle("Lưu danh sách nốt")
            .setPositiveButton("Lưu") { _, _ ->
                val name = nameInput.text.toString()
                val noteNamesInput = noteInput.text.toString()

                if (name.isNotBlank() && noteNamesInput.isNotBlank()) {
                    val noteNames = noteNamesInput
                        .split(",")
                        .map { it.trim().uppercase() }

                    // Chuyển tên nốt về index
                    val indexes = noteNames.mapNotNull { notesArray.indexOf(it).takeIf { it >= 0 } }

                    if (indexes.isNotEmpty()) {
                        lifecycleScope.launch {
                            dao.insertNotes(
                                NotesListEntity(
                                    id = 0,
                                    name = name,
                                    values = indexes.joinToString(",")
                                )
                            )
                            Toast.makeText(requireContext(), "Đã lưu!", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(requireContext(), "Danh sách nốt không hợp lệ", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .setNegativeButton("Hủy", null)

        return builder.create()
    }
}
