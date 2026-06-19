/*
 * Author: HAMAILI Ahmed-Imad
 */
package dev.iot.notes

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.iot.notes.data.DesktopNoteRepository

fun main() = application {
    val repository = DesktopNoteRepository()

    Window(
        onCloseRequest = ::exitApplication,
        title = "Kotlin Notes",
    ) {
        App(repository = repository)
    }
}
