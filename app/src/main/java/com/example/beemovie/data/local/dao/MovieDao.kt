package com.example.beemovie.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.beemovie.data.model.Movie

/**
 * DAO for Movie entity
 * Handles database operations for movies
 */
@Dao
interface MovieDao {

    @Query("SELECT * FROM movies WHERE isFavorite = 1 ORDER BY favoritedAt DESC")
    fun getFavoriteMovies(): LiveData<List<Movie>>

    @Query("SELECT * FROM movies WHERE imdbId = :movieId")
    suspend fun getMovieById(movieId: String): Movie?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: Movie)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<Movie>)

    @Update
    suspend fun updateMovie(movie: Movie)

    @Delete
    suspend fun deleteMovie(movie: Movie)

    @Query("UPDATE movies SET isFavorite = :isFavorite, favoritedAt = :favoritedAt WHERE imdbId = :movieId")
    suspend fun updateFavoriteStatus(movieId: String, isFavorite: Boolean, favoritedAt: Long)

    @Query("SELECT * FROM movies WHERE imdbId = :movieId AND isFavorite = 1")
    suspend fun getFavoriteMovieById(movieId: String): Movie?

    @Query("DELETE FROM movies WHERE isFavorite = 0")
    suspend fun deleteNonFavoriteMovies()
}

