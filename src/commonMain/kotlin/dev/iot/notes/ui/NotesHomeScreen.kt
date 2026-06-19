/*
 * Author: HAMAILI Ahmed-Imad
 */
package dev.iot.notes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.iot.notes.model.Note
import dev.iot.notes.ui.components.NoteCard
import dev.iot.notes.ui.theme.NoteColors

@Composable
fun NotesHomeScreen(
    notes: List<Note>,
    onCreateNote: () -> Unit,
    onSelectNote: (Note) -> Unit,
    onDeleteNote: (Note) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val filteredNotes = notes.filter { note ->
        val searchText = "${note.title} ${note.content}".lowercase()
        query.isBlank() || searchText.contains(query.lowercase())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NoteColors.Background)
            .padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Text(
                    text = "Kotlin Notes",
                    color = NoteColors.Text,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "Android and desktop notes with local storage.",
                    color = NoteColors.MutedText,
                    fontSize = 14.sp,
                )
            }

            Button(
                onClick = onCreateNote,
                colors = ButtonDefaults.buttonColors(containerColor = NoteColors.Primary),
            ) {
                Text("New note")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search notes by title or content") },
            singleLine = true,
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (filteredNotes.isEmpty()) {
            EmptyNotesState(hasQuery = query.isNotBlank())
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredNotes, key = { it.id }) { note ->
                    NoteCard(
                        note = note,
                        onClick = { onSelectNote(note) },
                        onDelete = { onDeleteNote(note) },
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyNotesState(hasQuery: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(NoteColors.Surface)
            .padding(34.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (hasQuery) "No matching note" else "No notes yet",
                color = NoteColors.Text,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (hasQuery) {
                    "Try another search term."
                } else {
                    "Create a first note to start writing."
                },
                color = NoteColors.MutedText,
            )
        }
    }
}
