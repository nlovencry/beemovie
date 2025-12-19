package com.example.beemovie.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data model for Playlist feature (optional/creative feature)
 * Allows users to organize favorite movies into playlists
 */
@Entity(tableName = "playlists")
data class Playlist(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

