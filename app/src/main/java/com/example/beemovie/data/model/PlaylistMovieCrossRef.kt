package com.example.beemovie.data.model

import androidx.room.Entity
import androidx.room.Index

/**
 * Cross-reference table for many-to-many relationship
 * between Playlist and Movie
 */
@Entity(
    tableName = "playlist_movie",
    primaryKeys = ["playlistId", "movieId"],
    indices = [Index("playlistId"), Index("movieId")]
)
data class PlaylistMovieCrossRef(
    val playlistId: Long,
    val movieId: String,
    val addedAt: Long = System.currentTimeMillis()
)

