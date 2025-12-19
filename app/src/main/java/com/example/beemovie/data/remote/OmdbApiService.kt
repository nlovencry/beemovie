package com.example.beemovie.data.remote

import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.model.MovieSearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit API service for OMDB API
 * API Key: You need to get your own API key from https://www.omdbapi.com/
 */
interface OmdbApiService {

    /**
     * Search movies by title
     * @param apiKey Your OMDB API key
     * @param searchQuery Movie title to search
     * @param page Page number (optional)
     */
    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") searchQuery: String,
        @Query("page") page: Int = 1
    ): Response<MovieSearchResponse>

    /**
     * Get movie details by IMDb ID
     * @param apiKey Your OMDB API key
     * @param imdbId IMDb ID of the movie
     * @param plot Plot length (short/full)
     */
    @GET("/")
    suspend fun getMovieDetail(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full"
    ): Response<Movie>
}

