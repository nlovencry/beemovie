package com.example.beemovie.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.beemovie.data.local.BeeMovieDatabase
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.remote.RetrofitClient
import com.example.beemovie.data.repository.MovieRepository
import com.example.beemovie.util.ApiConfig
import kotlinx.coroutines.launch

/**
 * ViewModel for Movie Detail screen
 * Manages movie details and favorite operations
 */
class MovieDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val apiKey = ApiConfig.OMDB_API_KEY

    private val database = BeeMovieDatabase.getDatabase(application)
    private val repository = MovieRepository(
        database.movieDao(),
        RetrofitClient.apiService,
        apiKey
    )

    private val _movie = MutableLiveData<Movie?>()
    val movie: LiveData<Movie?> = _movie

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _isFavorite = MutableLiveData<Boolean>()
    val isFavorite: LiveData<Boolean> = _isFavorite

    private val _favoriteToggled = MutableLiveData<Boolean>()
    val favoriteToggled: LiveData<Boolean> = _favoriteToggled

    /**
     * Load movie details by IMDb ID
     */
    fun loadMovieDetail(imdbId: String) {
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            val result = repository.getMovieDetail(imdbId)
            _isLoading.value = false

            result.fold(
                onSuccess = { movieDetail ->
                    _movie.value = movieDetail
                    _isFavorite.value = movieDetail.isFavorite
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to load movie details"
                }
            )
        }
    }

    /**
     * Toggle favorite status
     */
    fun toggleFavorite() {
        val currentMovie = _movie.value ?: return

        viewModelScope.launch {
            val result = repository.toggleFavorite(currentMovie)

            result.fold(
                onSuccess = { newStatus ->
                    _isFavorite.value = newStatus
                    _movie.value = currentMovie.copy(
                        isFavorite = newStatus,
                        favoritedAt = if (newStatus) System.currentTimeMillis() else 0L
                    )
                    _favoriteToggled.value = newStatus
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to update favorite"
                }
            )
        }
    }

    /**
     * Clear error message
     */
    fun clearError() {
        _errorMessage.value = null
    }
}

