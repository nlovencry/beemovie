package com.example.beemovie.ui.viewmodel

import android.app.Application
import android.util.Log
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

    private val TAG = "HomeViewModel"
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

    init {
        // Load popular movies on startup
        loadPopularMovies()
    }

    /**
     * Load popular movies on startup
     * Uses a default search term to show initial content
     */
    fun loadPopularMovies() {
        Log.d(TAG, "Loading popular movies on startup")

        if (!ApiConfig.isApiKeyConfigured()) {
            _errorMessage.value = "API key not configured. Please set your OMDB API key."
            Log.e(TAG, "API key is not configured!")
            return
        }

        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            // Use popular search terms to show initial movies
            val popularSearches = listOf("Batman", "Marvel", "Star Wars", "Avengers")
            val randomSearch = popularSearches.random()

            val result = repository.searchMovies(randomSearch)
            _isLoading.value = false

            result.fold(
                onSuccess = { movies ->
                    Log.d(TAG, "Popular movies loaded: ${movies.size} movies found")
                    _searchResults.value = movies
                },
                onFailure = { exception ->
                    val errorMsg = exception.message ?: "Failed to load movies"
                    Log.e(TAG, "Failed to load popular movies: $errorMsg", exception)
                    _errorMessage.value = errorMsg
                    _searchResults.value = emptyList()
                }
            )
        }
    }

    /**
     * Search movies by query
     */
    fun searchMovies(query: String) {
        if (query.isBlank()) {
            Log.d(TAG, "Search query is blank, clearing results")
            _searchResults.value = emptyList()
            return
        }

        // Check API key configuration
        if (!ApiConfig.isApiKeyConfigured()) {
            _errorMessage.value = "API key not configured. Please set your OMDB API key."
            Log.e(TAG, "API key is not configured!")
            return
        }

        Log.d(TAG, "Searching movies with query: $query")
        _searchQuery.value = query
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            val result = repository.searchMovies(query)
            _isLoading.value = false

            result.fold(
                onSuccess = { movies ->
                    Log.d(TAG, "Search successful: ${movies.size} movies found")
                    _searchResults.value = movies
                    if (movies.isEmpty()) {
                        _errorMessage.value = "No movies found for \"$query\""
                    }
                },
                onFailure = { exception ->
                    val errorMsg = exception.message ?: "Failed to search movies"
                    Log.e(TAG, "Search failed: $errorMsg", exception)
                    _errorMessage.value = errorMsg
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

