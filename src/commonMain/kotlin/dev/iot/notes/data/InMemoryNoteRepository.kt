/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Fallback repository used by previews and tests. Android and desktop provide
 * their own persistent implementations.
 */
package dev.iot.notes.data

import dev.iot.notes.model.Note

class InMemoryNoteRepository : NoteRepository {
    private var notes: List<Note> = emptyList()

    override fun loadNotes(): List<Note> = notes

    override fun saveNotes(notes: List<Note>) {
        this.notes = notes
    }
}
