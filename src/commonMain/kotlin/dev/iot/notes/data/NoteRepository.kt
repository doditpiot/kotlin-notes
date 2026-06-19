/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Small repository abstraction used to keep the UI independent from the
 * platform-specific storage implementation.
 */
package dev.iot.notes.data

import dev.iot.notes.model.Note

interface NoteRepository {
    fun loadNotes(): List<Note>
    fun saveNotes(notes: List<Note>)
}
