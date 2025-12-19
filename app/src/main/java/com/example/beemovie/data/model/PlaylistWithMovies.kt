package com.example.beemovie.data.model

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

/**
 * Playlist with its movies (for query results)
 */
data class PlaylistWithMovies(
    @Embedded
    val playlist: Playlist,

    @Relation(
        parentColumn = "id",
        entityColumn = "imdbId",
        associateBy = Junction(
            PlaylistMovieCrossRef::class,
            parentColumn = "playlistId",
            entityColumn = "movieId"
        )
    )
    val movies: List<Movie>
)

