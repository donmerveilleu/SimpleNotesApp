package com.example.simplenotesapp.Presenter

import com.example.simplenotesapp.Model.NoteRepository
import com.example.simplenotesapp.View.NoteContract

class NotePresenter(private val view: NoteContract.View) : NoteContract.Presenter {

    override fun loadNotes() {
        view.showNotes(NoteRepository.getAllNotes())
    }

    override fun addNote(title: String, content: String) {
        if (title.isBlank()) {
            view.showError("Title cannot be empty")
            return
        }
        NoteRepository.addNote(title, content)
        view.clearInput()
        loadNotes()
    }

    override fun deleteNote(id: Int) {
        NoteRepository.deleteNote(id)
        loadNotes()
    }
}