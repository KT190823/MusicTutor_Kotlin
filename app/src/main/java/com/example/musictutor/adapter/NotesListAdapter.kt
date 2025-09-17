package com.example.musictutor.adapter

import NotesList
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.musictutor.R

class NotesListAdapter(
    private val context: Context,
    private var notesList: MutableList<NotesList>,  // Dùng MutableList để cập nhật dễ hơn
    private val onDelete: (NotesList) -> Unit       // Callback khi bấm nút xóa
) : ArrayAdapter<NotesList>(context, 0, notesList) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup, ): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_notes_list, parent, false)

        val title = view.findViewById<TextView>(R.id.note_name)
        val deleteIcon = view.findViewById<ImageView>(R.id.delete_icon)

        val item = notesList[position]
        title.text = item.name

        // Xử lý sự kiện khi bấm vào icon thùng rác
        deleteIcon.setOnClickListener {
            onDelete(item)  // Gọi callback để xóa dữ liệu
        }

        return view
    }

    fun updateData(newList: List<NotesList>) {
        notesList.clear()
        notesList.addAll(newList)
        notifyDataSetChanged()
    }
}
