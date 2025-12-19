package com.example.beemovie.data.repository

import androidx.lifecycle.LiveData
import com.example.beemovie.data.local.dao.MovieDao
import com.example.beemovie.data.local.dao.PlaylistDao
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.model.Playlist
import com.example.beemovie.data.model.PlaylistMovieCrossRef
import com.example.beemovie.data.model.PlaylistWithMovies
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository for Playlist data
 * Manages playlist operations including movie associations
 */
class PlaylistRepository(
    private val playlistDao: PlaylistDao,
    private val movieDao: MovieDao
) {

    /**
     * Get all playlists
     */
    fun getAllPlaylists(): LiveData<List<Playlist>> {
        return playlistDao.getAllPlaylists()
    }

    /**
     * Get all playlists with their movies
     */
    fun getAllPlaylistsWithMovies(): LiveData<List<PlaylistWithMovies>> {
        return playlistDao.getAllPlaylistsWithMovies()
    }

    /**
     * Get playlist with its movies by ID
     */
    fun getPlaylistWithMovies(playlistId: Long): LiveData<PlaylistWithMovies> {
        return playlistDao.getPlaylistWithMovies(playlistId)
    }

    /**
     * Create a new playlist
     */
    suspend fun createPlaylist(name: String, description: String?): Result<Long> {
        return withContext(Dispatchers.IO) {
            try {
                val playlist = Playlist(
                    name = name,
                    description = description
                )
                val playlistId = playlistDao.insertPlaylist(playlist)
                Result.success(playlistId)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Update an existing playlist
     */
    suspend fun updatePlaylist(playlist: Playlist): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val updatedPlaylist = playlist.copy(updatedAt = System.currentTimeMillis())
                playlistDao.updatePlaylist(updatedPlaylist)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Delete a playlist
     */
    suspend fun deletePlaylist(playlist: Playlist): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                playlistDao.deletePlaylist(playlist)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Add a movie to a playlist
     */
    suspend fun addMovieToPlaylist(playlistId: Long, movie: Movie): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                // Ensure movie is in database
                movieDao.insertMovie(movie)

                // Create cross reference
                val crossRef = PlaylistMovieCrossRef(
                    playlistId = playlistId,
                    movieId = movie.imdbId
                )
                playlistDao.insertPlaylistMovieCrossRef(crossRef)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Remove a movie from a playlist
     */
    suspend fun removeMovieFromPlaylist(playlistId: Long, movieId: String): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                playlistDao.removeMovieFromPlaylist(playlistId, movieId)
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Check if a movie is in a playlist
     */
    suspend fun isMovieInPlaylist(playlistId: Long, movieId: String): Boolean {
        return withContext(Dispatchers.IO) {
            playlistDao.getPlaylistMovieCrossRef(playlistId, movieId) != null
        }
    }
}

