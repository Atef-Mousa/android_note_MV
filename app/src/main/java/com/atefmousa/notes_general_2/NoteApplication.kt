package com.atefmousa.notes_general_2

import android.app.Application
import com.atefmousa.notes_general_2.Repository.NoteRepository
import com.atefmousa.notes_general_2.Room.NoteDatabase

class NoteApplication: Application() {
    val database by lazy { NoteDatabase.getInstance(this) }
    val repository by lazy { NoteRepository(database.noteDao()) }
}