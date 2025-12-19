package com.example.beemovie.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

/**
 * Data model for Movie
 * Used for both API response and Room database
 */
@Entity(tableName = "movies")
data class Movie(
    @PrimaryKey
    @SerializedName("imdbID")
    val imdbId: String,

    @SerializedName("Title")
    val title: String,

    @SerializedName("Year")
    val year: String,

    @SerializedName("Poster")
    val poster: String,

    @SerializedName("Type")
    val type: String,

    // Additional fields for detail
    @SerializedName("Rated")
    val rated: String? = null,

    @SerializedName("Released")
    val released: String? = null,

    @SerializedName("Runtime")
    val runtime: String? = null,

    @SerializedName("Genre")
    val genre: String? = null,

    @SerializedName("Director")
    val director: String? = null,

    @SerializedName("Writer")
    val writer: String? = null,

    @SerializedName("Actors")
    val actors: String? = null,

    @SerializedName("Plot")
    val plot: String? = null,

    @SerializedName("Language")
    val language: String? = null,

    @SerializedName("Country")
    val country: String? = null,

    @SerializedName("Awards")
    val awards: String? = null,

    @SerializedName("imdbRating")
    val imdbRating: String? = null,

    @SerializedName("imdbVotes")
    val imdbVotes: String? = null,

    // For favorites
    var isFavorite: Boolean = false,
    var favoritedAt: Long = 0L
)

