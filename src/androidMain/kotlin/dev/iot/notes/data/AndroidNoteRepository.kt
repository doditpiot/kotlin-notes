/*
 * Author: HAMAILI Ahmed-Imad
 *
 * Android storage implementation backed by SharedPreferences.
 */
package dev.iot.notes.data

import android.content.Context
import dev.iot.notes.model.Note
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

class AndroidNoteRepository(context: Context) : NoteRepository {
    private val preferences = context.getSharedPreferences("kotlin_notes", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = true }

    override fun loadNotes(): List<Note> {
        val raw = preferences.getString(KEY_NOTES, null) ?: return emptyList()
        return runCatching {
            json.decodeFromString(ListSerializer(Note.serializer()), raw)
        }.getOrDefault(emptyList())
    }

    override fun saveNotes(notes: List<Note>) {
        val raw = json.encodeToString(ListSerializer(Note.serializer()), notes)
        preferences.edit().putString(KEY_NOTES, raw).apply()
    }

    companion object {
        private const val KEY_NOTES = "notes_json"
    }
}
