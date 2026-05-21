package com.example.simplenotesapp.View

import com.example.simplenotesapp.Model.Note

interface NoteContract {

    interface View {
        fun showNotes(notes: List<Note>)
        fun showError(message: String)
        fun clearInput()
    }

    interface Presenter {
        fun loadNotes()
        fun addNote(title: String, content: String)
        fun deleteNote(id: Int)
    }
}