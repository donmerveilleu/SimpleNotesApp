package com.example.simplenotesapp.Model

object NoteRepository {
    private val notes = mutableListOf<Note>()
    private var nextId = 1

    fun addNote(title: String, content: String) {
        notes.add(Note(nextId++, title, content))
    }

    fun getAllNotes(): List<Note> = notes.toList()

    fun deleteNote(id: Int) {
        notes.removeAll { it.id == id }
    }
}