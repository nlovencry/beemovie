package com.example.beemovie.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.beemovie.data.model.Playlist
import com.example.beemovie.data.model.PlaylistMovieCrossRef
import com.example.beemovie.data.model.PlaylistWithMovies

/**
 * DAO for Playlist entity
 * Handles database operations for playlists
 */
@Dao
interface PlaylistDao {

    @Query("SELECT * FROM playlists ORDER BY createdAt DESC")
    fun getAllPlaylists(): LiveData<List<Playlist>>

    @Query("SELECT * FROM playlists WHERE id = :playlistId")
    suspend fun getPlaylistById(playlistId: Long): Playlist?

    @Transaction
    @Query("SELECT * FROM playlists WHERE id = :playlistId")
    fun getPlaylistWithMovies(playlistId: Long): LiveData<PlaylistWithMovies>

    @Transaction
    @Query("SELECT * FROM playlists ORDER BY createdAt DESC")
    fun getAllPlaylistsWithMovies(): LiveData<List<PlaylistWithMovies>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlaylist(playlist: Playlist): Long

    @Update
    suspend fun updatePlaylist(playlist: Playlist)

    @Delete
    suspend fun deletePlaylist(playlist: Playlist)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlaylistMovieCrossRef(crossRef: PlaylistMovieCrossRef)

    @Delete
    suspend fun deletePlaylistMovieCrossRef(crossRef: PlaylistMovieCrossRef)

    @Query("DELETE FROM playlist_movie WHERE playlistId = :playlistId AND movieId = :movieId")
    suspend fun removeMovieFromPlaylist(playlistId: Long, movieId: String)

    @Query("SELECT * FROM playlist_movie WHERE playlistId = :playlistId AND movieId = :movieId")
    suspend fun getPlaylistMovieCrossRef(playlistId: Long, movieId: String): PlaylistMovieCrossRef?
}

