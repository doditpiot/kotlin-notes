/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Contains the note operations used by the Compose screens. Keeping these
 * operations outside the UI makes the application easier to test and maintain.
 */
package dev.iot.notes.data

import dev.iot.notes.model.Note
import kotlin.random.Random
import kotlinx.datetime.Clock

class NotesController(private val repository: NoteRepository) {
    fun load(): List<Note> = repository.loadNotes()

    fun createNote(notes: List<Note>, title: String = "Untitled note"): Pair<List<Note>, Note> {
        val now = Clock.System.now().toEpochMilliseconds()
        val note = Note(
            id = "note-${now}-${Random.nextInt(1000, 9999)}",
            title = title.ifBlank { "Untitled note" },
            content = "",
            createdAt = now,
            updatedAt = now,
        )
        val updatedNotes = listOf(note) + notes
        repository.saveNotes(updatedNotes)
        return updatedNotes to note
    }

    fun updateNote(notes: List<Note>, note: Note, title: String, content: String): List<Note> {
        val updatedNote = note.copy(
            title = title.ifBlank { "Untitled note" },
            content = content,
            updatedAt = Clock.System.now().toEpochMilliseconds(),
        )
        val updatedNotes = notes.map { if (it.id == note.id) updatedNote else it }
        repository.saveNotes(updatedNotes)
        return updatedNotes
    }

    fun deleteNote(notes: List<Note>, noteId: String): List<Note> {
        val updatedNotes = notes.filterNot { it.id == noteId }
        repository.saveNotes(updatedNotes)
        return updatedNotes
    }
}
