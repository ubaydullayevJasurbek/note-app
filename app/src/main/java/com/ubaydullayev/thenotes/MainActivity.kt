package com.ubaydullayev.thenotes

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.ubaydullayev.thenotes.database.NoteDatabase
import com.ubaydullayev.thenotes.repository.NoteRepository
import com.ubaydullayev.thenotes.viewmodel.NoteViewModel
import com.ubaydullayev.thenotes.viewmodel.NoteViewModelFactory

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    lateinit var noteViewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupViewModel()
    }

    private fun setupViewModel() {
        val noteRepository = NoteRepository(NoteDatabase(this))
        val viewModelProviderFactory = NoteViewModelFactory(application, noteRepository)
        noteViewModel = ViewModelProvider(this, viewModelProviderFactory)[NoteViewModel::class.java]
    }
}
