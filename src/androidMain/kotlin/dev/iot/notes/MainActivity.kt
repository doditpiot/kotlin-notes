/*
 * Author: HAMAILI Ahmed-Imad
 */
package dev.iot.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dev.iot.notes.data.AndroidNoteRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = AndroidNoteRepository(this)
        setContent {
            App(repository = repository)
        }
    }
}
