package com.example.beemovie.data.repository

import android.util.Log
import androidx.lifecycle.LiveData
import com.example.beemovie.data.local.dao.MovieDao
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.remote.OmdbApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repository for Movie data
 * Single source of truth for movie data from both API and local database
 */
class MovieRepository(
    private val movieDao: MovieDao,
    private val apiService: OmdbApiService,
    private val apiKey: String
) {
    private val TAG = "MovieRepository"

    /**
     * Get all favorite movies from local database
     */
    fun getFavoriteMovies(): LiveData<List<Movie>> {
        return movieDao.getFavoriteMovies()
    }

    /**
     * Search movies from API
     */
    suspend fun searchMovies(query: String, page: Int = 1): Result<List<Movie>> {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Calling API: query=$query, page=$page, apiKey=${apiKey.take(4)}****")
                val response = apiService.searchMovies(apiKey, query, page)

                Log.d(TAG, "API Response: code=${response.code()}, isSuccessful=${response.isSuccessful}")

                if (response.isSuccessful) {
                    val body = response.body()
                    Log.d(TAG, "Response body: Response=${body?.response}, Error=${body?.error}")

                    if (body?.response == "True" && body.search != null) {
                        Log.d(TAG, "Success: Found ${body.search.size} movies")
                        Result.success(body.search)
                    } else {
                        val error = body?.error ?: "Unknown error"
                        Log.e(TAG, "API returned error: $error")
                        Result.failure(Exception(error))
                    }
                } else {
                    val error = "API error: ${response.code()} - ${response.message()}"
                    Log.e(TAG, error)
                    Result.failure(Exception(error))
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception during API call", e)
                Result.failure(e)
            }
        }
    }

    /**
     * Get movie detail from API
     */
    suspend fun getMovieDetail(imdbId: String): Result<Movie> {
        return withContext(Dispatchers.IO) {
            try {
                // First check if movie exists in local database
                val localMovie = movieDao.getMovieById(imdbId)
                if (localMovie != null && localMovie.plot != null) {
                    return@withContext Result.success(localMovie)
                }

                // If not in database or incomplete, fetch from API
                val response = apiService.getMovieDetail(apiKey, imdbId)
                if (response.isSuccessful) {
                    val movie = response.body()
                    if (movie != null) {
                        // Preserve favorite status if exists locally
                        val finalMovie = if (localMovie != null) {
                            movie.copy(
                                isFavorite = localMovie.isFavorite,
                                favoritedAt = localMovie.favoritedAt
                            )
                        } else {
                            movie
                        }
                        movieDao.insertMovie(finalMovie)
                        Result.success(finalMovie)
                    } else {
                        Result.failure(Exception("Movie not found"))
                    }
                } else {
                    Result.failure(Exception("API error: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Toggle favorite status of a movie
     */
    suspend fun toggleFavorite(movie: Movie): Result<Boolean> {
        return withContext(Dispatchers.IO) {
            try {
                val newFavoriteStatus = !movie.isFavorite
                val favoritedAt = if (newFavoriteStatus) System.currentTimeMillis() else 0L

                // Update or insert movie with new favorite status
                val updatedMovie = movie.copy(
                    isFavorite = newFavoriteStatus,
                    favoritedAt = favoritedAt
                )
                movieDao.insertMovie(updatedMovie)

                Result.success(newFavoriteStatus)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    /**
     * Check if a movie is favorited
     */
    suspend fun isFavorite(imdbId: String): Boolean {
        return withContext(Dispatchers.IO) {
            val movie = movieDao.getMovieById(imdbId)
            movie?.isFavorite == true
        }
    }

    /**
     * Get movie from local database
     */
    suspend fun getLocalMovie(imdbId: String): Movie? {
        return withContext(Dispatchers.IO) {
            movieDao.getMovieById(imdbId)
        }
    }
}

