package com.example.musictutor.components

import NotesList
import android.app.Dialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.musictutor.R
import com.example.musictutor.adapter.NotesListAdapter
import com.example.musictutor.daos.NotesListDao
import com.example.musictutor.entities.NotesListEntity

class PickDialogFragment(
    private val dao: NotesListDao,
    private val onPicked: (List<Int>) -> Unit
) : DialogFragment() {

    private lateinit var adapter: NotesListAdapter
    private var allNotes: MutableList<NotesList> = mutableListOf()

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_pick_notes, null)
        val searchInput = view.findViewById<EditText>(R.id.search_input)
        val listView = view.findViewById<ListView>(R.id.notes_list)

        adapter = NotesListAdapter(requireContext(), allNotes) { note ->
            deleteNote(note)
        }
        listView.adapter = adapter

        // Load dữ liệu ban đầu từ DB
        fetchNotes()

        // Xử lý sự kiện chọn danh sách nốt
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedNotes = allNotes[position].values
            onPicked(selectedNotes) // Trả về danh sách index của nốt
            dismiss()
        }

        // Xử lý tìm kiếm
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchNotes(s.toString())
            }
        })

        builder.setView(view)
            .setTitle("Chọn danh sách nốt")
            .setNegativeButton("Hủy", null)

        return builder.create()
    }

    private fun fetchNotes() {
        lifecycleScope.launch {
            val notes = dao.getAllNotes().map { entity ->
                NotesList(entity.id, entity.name, entity.values.split(',').map { it.toIntOrNull() ?: 0 })
            }
            allNotes.clear()
            allNotes.addAll(notes)
            adapter.notifyDataSetChanged()
        }
    }

    private fun searchNotes(query: String) {
        lifecycleScope.launch {
            val filteredNotes = dao.searchNotes("%$query%").map { entity ->
                NotesList(entity.id, entity.name, entity.values.split(',').map { it.toIntOrNull() ?: 0 })
            }
            adapter.updateData(filteredNotes)
        }
    }

    private fun deleteNote(note: NotesList) {
        lifecycleScope.launch {
            dao.deleteNotes(NotesListEntity(id = note.id, name = note.name, values = note.values.joinToString(",")))  // Xóa trong DB
            allNotes.remove(note)        // Xóa trong danh sách
            adapter.notifyDataSetChanged() // Cập nhật giao diện
        }
    }
}
