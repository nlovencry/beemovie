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
 * ViewModel for Home screen
 * Manages movie search and display
 */
class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val apiKey = ApiConfig.OMDB_API_KEY

    private val database = BeeMovieDatabase.getDatabase(application)
    private val repository = MovieRepository(
        database.movieDao(),
        RetrofitClient.apiService,
        apiKey
    )

    private val _searchResults = MutableLiveData<List<Movie>>()
    val searchResults: LiveData<List<Movie>> = _searchResults

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private val _searchQuery = MutableLiveData<String>()
    val searchQuery: LiveData<String> = _searchQuery

    /**
     * Search movies by query
     */
    fun searchMovies(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        _searchQuery.value = query
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            val result = repository.searchMovies(query)
            _isLoading.value = false

            result.fold(
                onSuccess = { movies ->
                    _searchResults.value = movies
                },
                onFailure = { exception ->
                    _errorMessage.value = exception.message ?: "Failed to search movies"
                    _searchResults.value = emptyList()
                }
            )
        }
    }

    /**
     * Clear search results
     */
    fun clearSearch() {
        _searchQuery.value = ""
        _searchResults.value = emptyList()
        _errorMessage.value = null
    }

    /**
     * Clear error message
     */
    fun clearError() {
        _errorMessage.value = null
    }
}

