package com.example.beemovie.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.beemovie.data.local.dao.MovieDao
import com.example.beemovie.data.local.dao.PlaylistDao
import com.example.beemovie.data.model.Movie
import com.example.beemovie.data.model.Playlist
import com.example.beemovie.data.model.PlaylistMovieCrossRef

/**
 * Room Database for BeeMovie app
 * Manages Movie, Playlist, and PlaylistMovieCrossRef entities
 */
@Database(
    entities = [Movie::class, Playlist::class, PlaylistMovieCrossRef::class],
    version = 1,
    exportSchema = false
)
abstract class BeeMovieDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao
    abstract fun playlistDao(): PlaylistDao

    companion object {
        @Volatile
        private var INSTANCE: BeeMovieDatabase? = null

        fun getDatabase(context: Context): BeeMovieDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BeeMovieDatabase::class.java,
                    "bee_movie_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

