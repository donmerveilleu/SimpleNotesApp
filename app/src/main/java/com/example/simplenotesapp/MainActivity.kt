package com.example.simplenotesapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.simplenotesapp.Adapter.NoteAdapter
import com.example.simplenotesapp.databinding.ActivityMainBinding
import com.example.simplenotesapp.Model.Note
import com.example.simplenotesapp.Presenter.NotePresenter
import com.example.simplenotesapp.View.NoteContract

class MainActivity : AppCompatActivity(), NoteContract.View {

    private lateinit var binding: ActivityMainBinding
    private lateinit var presenter: NoteContract.Presenter
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = NotePresenter(this)

        adapter = NoteAdapter(emptyList()) { id -> presenter.deleteNote(id) }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.btnAdd.setOnClickListener {
            presenter.addNote(
                binding.etTitle.text.toString(),
                binding.etContent.text.toString()
            )
        }

        presenter.loadNotes()
    }

    override fun showNotes(notes: List<Note>) {
        adapter.updateNotes(notes)
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun clearInput() {
        binding.etTitle.text.clear()
        binding.etContent.text.clear()
    }
}