package com.example.mynotes

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NotesViewModel: ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())

    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(title: String,body: String){

        val newNote = Note(
            title = title,
            body = body
        )

        _notes.value = listOf(newNote) + _notes.value
    }

    fun deleteNote(noteId: Long){
        _notes.value = _notes.value.filter { note ->
            note.id != noteId
        }
    }
}