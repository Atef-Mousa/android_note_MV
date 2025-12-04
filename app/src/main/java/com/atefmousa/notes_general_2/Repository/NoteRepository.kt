package com.atefmousa.notes_general_2.Repository

import com.atefmousa.notes_general_2.Model.Note
import com.atefmousa.notes_general_2.Room.NoteDao

class NoteRepository(private val notedao: NoteDao) {
    suspend fun insert(note: Note) = notedao.insert(note)
    suspend fun delete(note: Note) = notedao.delete(note)
    suspend fun update(note: Note) = notedao.update(note)
    suspend fun deleteAllNotes() = notedao.deleteAllNotes()
    fun getAllNote() = notedao.getAllNote()

}