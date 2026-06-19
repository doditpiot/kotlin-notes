/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Entry point for the shared Compose UI.
 */
package dev.iot.notes

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import dev.iot.notes.data.InMemoryNoteRepository
import dev.iot.notes.data.NoteRepository
import dev.iot.notes.ui.NotesAppScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(repository: NoteRepository = InMemoryNoteRepository()) {
    MaterialTheme {
        NotesAppScreen(repository = repository)
    }
}
