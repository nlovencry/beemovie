package com.example.beemovie.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.beemovie.data.local.BeeMovieDatabase
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.repository.MovieRepository
import com.example.beemovie.data.remote.RetrofitClient
import com.example.beemovie.util.ApiConfig

/**
 * ViewModel for Favorites screen
 * Manages favorite movies list
 */
class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val apiKey = ApiConfig.OMDB_API_KEY

    private val database = BeeMovieDatabase.getDatabase(application)
    private val repository = MovieRepository(
        database.movieDao(),
        RetrofitClient.apiService,
        apiKey
    )

    /**
     * LiveData for favorite movies
     * Automatically updates when database changes
     */
    val favoriteMovies: LiveData<List<Movie>> = repository.getFavoriteMovies()
}

