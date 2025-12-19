package com.example.beemovie.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.beemovie.data.local.BeeMovieDatabase
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.model.Playlist
import com.example.beemovie.data.model.PlaylistWithMovies
import com.example.beemovie.data.repository.PlaylistRepository
import kotlinx.coroutines.launch

/**
 * ViewModel for Playlist management
 * Handles playlist creation, updates, and movie associations
 */
class PlaylistViewModel(application: Application) : AndroidViewModel(application) {

    private val database = BeeMovieDatabase.getDatabase(application)
    private val repository = PlaylistRepository(
        database.playlistDao(),
        database.movieDao()
    )

    val allPlaylists: LiveData<List<Playlist>> = repository.getAllPlaylists()
    val allPlaylistsWithMovies: LiveData<List<PlaylistWithMovies>> = repository.getAllPlaylistsWithMovies()

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _successMessage = MutableLiveData<String?>()
    val successMessage: LiveData<String?> = _successMessage

    /**
     * Create a new playlist
     */
    fun createPlaylist(name: String, description: String?) {
        viewModelScope.launch {
            val result = repository.createPlaylist(name, description)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Playlist created successfully"
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to create playlist"
                }
            )
        }
    }

    /**
     * Update an existing playlist
     */
    fun updatePlaylist(playlist: Playlist) {
        viewModelScope.launch {
            val result = repository.updatePlaylist(playlist)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Playlist updated successfully"
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to update playlist"
                }
            )
        }
    }

    /**
     * Delete a playlist
     */
    fun deletePlaylist(playlist: Playlist) {
        viewModelScope.launch {
            val result = repository.deletePlaylist(playlist)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Playlist deleted successfully"
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to delete playlist"
                }
            )
        }
    }

    /**
     * Add a movie to a playlist
     */
    fun addMovieToPlaylist(playlistId: Long, movie: Movie) {
        viewModelScope.launch {
            val result = repository.addMovieToPlaylist(playlistId, movie)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Movie added to playlist"
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to add movie"
                }
            )
        }
    }

    /**
     * Remove movie from playlist
     */
    fun removeMovieFromPlaylist(playlistId: Long, movieId: String) {
        viewModelScope.launch {
            val result = repository.removeMovieFromPlaylist(playlistId, movieId)
            result.fold(
                onSuccess = {
                    _successMessage.value = "Movie removed from playlist"
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to remove movie"
                }
            )
        }
    }

    /**
     * Get playlist with movies by ID
     */
    fun getPlaylistWithMovies(playlistId: Long): LiveData<PlaylistWithMovies> {
        return repository.getPlaylistWithMovies(playlistId)
    }

    /**
     * Clear messages
     */
    fun clearMessages() {
        _errorMessage.value = null
        _successMessage.value = null
    }
}

