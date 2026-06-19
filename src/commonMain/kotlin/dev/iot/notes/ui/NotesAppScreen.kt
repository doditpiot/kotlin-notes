/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Shared screen coordinator. It decides whether the user is browsing notes or
 * editing a selected note.
 */
package dev.iot.notes.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import dev.iot.notes.data.NoteRepository
import dev.iot.notes.data.NotesController
import dev.iot.notes.model.Note

@Composable
fun NotesAppScreen(repository: NoteRepository) {
    val controller = remember(repository) { NotesController(repository) }
    var notes by remember { mutableStateOf<List<Note>>(emptyList()) }
    var selectedNote by remember { mutableStateOf<Note?>(null) }

    LaunchedEffect(controller) {
        notes = controller.load()
    }

    val currentNote = selectedNote
    if (currentNote == null) {
        NotesHomeScreen(
            notes = notes,
            onCreateNote = {
                val (updatedNotes, createdNote) = controller.createNote(notes)
                notes = updatedNotes
                selectedNote = createdNote
            },
            onSelectNote = { selectedNote = it },
            onDeleteNote = { note ->
                notes = controller.deleteNote(notes, note.id)
            },
        )
    } else {
        NoteEditorScreen(
            note = currentNote,
            onBack = { selectedNote = null },
            onDelete = {
                notes = controller.deleteNote(notes, currentNote.id)
                selectedNote = null
            },
            onSave = { title, content ->
                notes = controller.updateNote(notes, currentNote, title, content)
                selectedNote = notes.firstOrNull { it.id == currentNote.id }
            },
        )
    }
}
