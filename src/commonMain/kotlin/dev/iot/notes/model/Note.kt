/*
 * Author: HAMAILI Ahmed-Imad
 * Project: Kotlin Notes
 *
 * Shared note model used by both the Android and desktop clients.
 */
package dev.iot.notes.model

import kotlinx.serialization.Serializable

@Serializable
data class Note(
    val id: String,
    val title: String,
    val content: String,
    val createdAt: Long,
    val updatedAt: Long,
)
