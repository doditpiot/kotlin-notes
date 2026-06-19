/*
 * Author: HAMAILI Ahmed-Imad
 */
package dev.iot.notes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.iot.notes.model.Note
import dev.iot.notes.ui.theme.NoteColors
import dev.iot.notes.util.formatTimestamp

@Composable
fun NoteEditorScreen(
    note: Note,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onSave: (String, String) -> Unit,
) {
    var title by remember(note.id) { mutableStateOf(note.title) }
    var content by remember(note.id) { mutableStateOf(note.content) }
    var hasUnsavedChanges by remember(note.id) { mutableStateOf(false) }

    LaunchedEffect(title, content) {
        hasUnsavedChanges = title != note.title || content != note.content
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NoteColors.Background)
            .padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            TextButton(onClick = onBack) {
                Text("Back")
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(containerColor = NoteColors.Danger),
                ) {
                    Text("Delete")
                }

                Button(
                    onClick = {
                        onSave(title, content)
                        hasUnsavedChanges = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NoteColors.Primary),
                    enabled = hasUnsavedChanges,
                ) {
                    Text("Save")
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp))
                .background(NoteColors.Surface)
                .padding(22.dp),
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Title") },
                singleLine = true,
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Created ${formatTimestamp(note.createdAt)} · Updated ${formatTimestamp(note.updatedAt)}",
                color = NoteColors.MutedText,
                fontSize = 13.sp,
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Content",
                color = NoteColors.Text,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                placeholder = { Text("Write the note content here...") },
            )
        }
    }
}
