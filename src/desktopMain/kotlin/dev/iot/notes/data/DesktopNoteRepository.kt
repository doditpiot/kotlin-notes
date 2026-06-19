/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Desktop storage implementation backed by a JSON file in the user home
 * directory. This keeps the desktop version useful without requiring a server.
 */
package dev.iot.notes.data

import dev.iot.notes.model.Note
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

class DesktopNoteRepository(
    private val storagePath: Path = Paths.get(
        System.getProperty("user.home"),
        ".kotlin-notes",
        "notes.json",
    )
) : NoteRepository {
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = true }

    override fun loadNotes(): List<Note> {
        if (!Files.exists(storagePath)) return emptyList()

        return runCatching {
            val raw = Files.readString(storagePath)
            json.decodeFromString(ListSerializer(Note.serializer()), raw)
        }.getOrDefault(emptyList())
    }

    override fun saveNotes(notes: List<Note>) {
        Files.createDirectories(storagePath.parent)
        val raw = json.encodeToString(ListSerializer(Note.serializer()), notes)
        Files.writeString(storagePath, raw)
    }
}
