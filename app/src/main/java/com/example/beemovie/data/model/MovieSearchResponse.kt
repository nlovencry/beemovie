package com.example.beemovie.data.model

import com.google.gson.annotations.SerializedName

/**
 * Response model for movie search API
 */
data class MovieSearchResponse(
    @SerializedName("Search")
    val search: List<Movie>?,

    @SerializedName("totalResults")
    val totalResults: String?,

    @SerializedName("Response")
    val response: String,

    @SerializedName("Error")
    val error: String?
)

