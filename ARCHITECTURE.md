# BeeMovie - Architecture & Data Structure Documentation

## 🏗️ Arsitektur Aplikasi

Aplikasi ini menggunakan **MVVM (Model-View-ViewModel)** dengan **Repository Pattern** untuk pemisahan yang jelas antara layer Data dan UI.

```
┌─────────────────────────────────────────────────────┐
│                    UI Layer                          │
│  ┌──────────┐  ┌──────────┐  ┌───────────────┐    │
│  │ Fragment │──│ Adapter  │  │  ViewModel    │    │
│  └──────────┘  └──────────┘  └───────────────┘    │
└─────────────────────────────────────────────────────┘
                        │
                        ▼
┌─────────────────────────────────────────────────────┐
│              Repository Layer                        │
│  ┌──────────────────────────────────────────────┐  │
│  │         MovieRepository                      │  │
│  │         PlaylistRepository                   │  │
│  └──────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────┘
                        │
          ┌─────────────┴─────────────┐
          ▼                           ▼
┌──────────────────┐        ┌──────────────────┐
│   Local Data     │        │   Remote Data    │
│  (Room DB)       │        │  (Retrofit API)  │
│  - MovieDao      │        │  - OmdbApi       │
│  - PlaylistDao   │        │                  │
└──────────────────┘        └──────────────────┘
```

## 📊 Struktur Data

### 1. Layer Data (Data Layer)

#### A. Model (Data Classes)

**Movie.kt**
```kotlin
@Entity(tableName = "movies")
data class Movie(
    @PrimaryKey
    val imdbId: String,          // Unique ID dari IMDB
    val title: String,           // Judul film
    val year: String,            // Tahun rilis
    val poster: String,          // URL poster
    val type: String,            // Tipe (movie/series)
    
    // Detail tambahan
    val rated: String?,          // Rating (PG-13, R, etc)
    val released: String?,       // Tanggal rilis
    val runtime: String?,        // Durasi
    val genre: String?,          // Genre
    val director: String?,       // Sutradara
    val actors: String?,         // Aktor
    val plot: String?,           // Sinopsis
    val imdbRating: String?,     // Rating IMDB
    
    // Untuk favorit
    var isFavorite: Boolean = false,     // Status favorit
    var favoritedAt: Long = 0L           // Timestamp favorit
)
```

**Playlist.kt** (Fitur Kreatif)
```kotlin
@Entity(tableName = "playlists")
data class Playlist(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,            // ID otomatis
    val name: String,            // Nama playlist
    val description: String?,    // Deskripsi (opsional)
    val createdAt: Long,         // Waktu dibuat
    val updatedAt: Long          // Waktu diupdate
)
```

**PlaylistMovieCrossRef.kt** (Relasi Many-to-Many)
```kotlin
@Entity(
    tableName = "playlist_movie",
    primaryKeys = ["playlistId", "movieId"]
)
data class PlaylistMovieCrossRef(
    val playlistId: Long,        // ID playlist
    val movieId: String,         // ID film
    val addedAt: Long            // Waktu ditambahkan
)
```

#### B. Local Database (Room)

**BeeMovieDatabase.kt**
```kotlin
@Database(
    entities = [Movie::class, Playlist::class, PlaylistMovieCrossRef::class],
    version = 1
)
abstract class BeeMovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
    abstract fun playlistDao(): PlaylistDao
}
```

**MovieDao.kt** - Operasi database untuk Movie
- `getFavoriteMovies()`: Ambil semua film favorit
- `getMovieById()`: Ambil film berdasarkan ID
- `insertMovie()`: Simpan film ke database
- `updateFavoriteStatus()`: Update status favorit
- `deleteMovie()`: Hapus film

**PlaylistDao.kt** - Operasi database untuk Playlist
- `getAllPlaylists()`: Ambil semua playlist
- `getPlaylistWithMovies()`: Ambil playlist beserta filmnya
- `insertPlaylist()`: Buat playlist baru
- `insertPlaylistMovieCrossRef()`: Tambah film ke playlist
- `deletePlaylist()`: Hapus playlist

#### C. Remote API (Retrofit)

**OmdbApiService.kt**
```kotlin
interface OmdbApiService {
    @GET("/")
    suspend fun searchMovies(
        @Query("apikey") apiKey: String,
        @Query("s") searchQuery: String,
        @Query("page") page: Int = 1
    ): Response<MovieSearchResponse>
    
    @GET("/")
    suspend fun getMovieDetail(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String
    ): Response<Movie>
}
```

**RetrofitClient.kt** - Konfigurasi Retrofit
- Base URL: `https://www.omdbapi.com/`
- OkHttp dengan logging interceptor
- Gson converter untuk JSON

#### D. Repository (Single Source of Truth)

**MovieRepository.kt**
- Menjembatani antara API dan Database
- Logika bisnis untuk data movie
- Menentukan kapan fetch dari API atau database

**PlaylistRepository.kt**
- Mengelola operasi playlist
- Handle relasi many-to-many
- Sinkronisasi data playlist dan movie

### 2. Layer UI (UI Layer)

#### A. Fragment (Screens)

**HomeFragment.kt** - Halaman Utama
- Search bar untuk cari film
- RecyclerView dengan GridLayoutManager (2 kolom)
- Navigasi ke detail saat klik film

**MovieDetailFragment.kt** - Halaman Detail
- Tampilkan semua informasi film
- Button favorit (toggle add/remove)
- Load image dengan Glide

**FavoritesFragment.kt** - Halaman Favorit
- List semua film favorit
- Data dari Room database
- Update otomatis dengan LiveData

**PlaylistsFragment.kt** - Halaman Playlist (Kreatif)
- List semua playlist
- FAB untuk buat playlist baru
- Dialog untuk input nama & deskripsi

#### B. Adapter (RecyclerView)

**MovieAdapter.kt**
- Menampilkan list movie dalam grid
- ViewHolder dengan ViewBinding
- DiffUtil untuk update efisien
- Click listener untuk navigasi

**PlaylistAdapter.kt**
- Menampilkan list playlist
- Long click untuk delete
- Click untuk lihat isi playlist

#### C. ViewModel (Business Logic)

**HomeViewModel.kt**
- Handle search query
- Manage loading state
- Error handling
- Debounce untuk search (500ms)

**MovieDetailViewModel.kt**
- Load detail dari API/database
- Toggle favorite status
- Update UI dengan LiveData

**FavoritesViewModel.kt**
- Expose LiveData dari database
- Otomatis update saat data berubah

**PlaylistViewModel.kt**
- CRUD operations untuk playlist
- Add/remove movie dari playlist
- Success/error messaging

## 🔄 Data Flow Example

### Contoh: Search Movie

```
1. User mengetik "Batman" di search bar
   ↓
2. HomeFragment menangkap text change
   ↓
3. Debounce 500ms (tunggu user selesai ketik)
   ↓
4. HomeViewModel.searchMovies("Batman")
   ↓
5. MovieRepository.searchMovies("Batman")
   ↓
6. OmdbApiService.searchMovies(apiKey, "Batman")
   ↓
7. API response → List<Movie>
   ↓
8. ViewModel update LiveData
   ↓
9. Fragment observe LiveData
   ↓
10. Adapter tampilkan hasil di RecyclerView
```

### Contoh: Toggle Favorite

```
1. User klik button "Add to Favorites"
   ↓
2. MovieDetailFragment → ViewModel.toggleFavorite()
   ↓
3. MovieDetailViewModel → Repository.toggleFavorite(movie)
   ↓
4. Repository update movie.isFavorite = true
   ↓
5. MovieDao.insertMovie(updatedMovie)
   ↓
6. Database menyimpan perubahan
   ↓
7. LiveData emit perubahan
   ↓
8. UI update button → "Remove from Favorites"
   ↓
9. Toast "Added to favorites"
```

## 📝 Design Patterns yang Digunakan

### 1. MVVM (Model-View-ViewModel)
- **Model**: Data classes, Room entities
- **View**: Fragments, Adapters
- **ViewModel**: Business logic, LiveData

### 2. Repository Pattern
- Single source of truth
- Abstraksi data source (API vs Database)
- Caching strategy

### 3. Observer Pattern
- LiveData untuk reactive UI
- Automatic UI updates
- Lifecycle-aware

### 4. Singleton Pattern
- Database instance
- Retrofit client
- API service

### 5. Adapter Pattern
- RecyclerView Adapters
- Retrofit converters

## 🎯 Keunggulan Arsitektur Ini

### ✅ Separation of Concerns
- Data layer terpisah dari UI
- Mudah di-maintain dan di-test
- Perubahan UI tidak affect data logic

### ✅ Reusability
- Repository bisa dipakai berbagai ViewModel
- Adapter bisa dipakai berbagai Fragment

### ✅ Testability
- Setiap layer bisa di-test independent
- Mock dependencies dengan mudah

### ✅ Scalability
- Mudah tambah fitur baru
- Tidak break existing code

### ✅ Reactive UI
- LiveData otomatis update UI
- Tidak perlu manual refresh

## 📊 Database Schema

```sql
-- Table: movies
CREATE TABLE movies (
    imdbId TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    year TEXT,
    poster TEXT,
    type TEXT,
    -- ... fields lainnya
    isFavorite INTEGER,
    favoritedAt INTEGER
);

-- Table: playlists
CREATE TABLE playlists (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    description TEXT,
    createdAt INTEGER,
    updatedAt INTEGER
);

-- Table: playlist_movie (Junction Table)
CREATE TABLE playlist_movie (
    playlistId INTEGER,
    movieId TEXT,
    addedAt INTEGER,
    PRIMARY KEY (playlistId, movieId),
    FOREIGN KEY (playlistId) REFERENCES playlists(id),
    FOREIGN KEY (movieId) REFERENCES movies(imdbId)
);
```

## 🔐 Best Practices Implemented

1. **ViewBinding** - Type-safe view access
2. **Coroutines** - Async operations
3. **LiveData** - Lifecycle-aware observables
4. **DiffUtil** - Efficient list updates
5. **Repository Pattern** - Data abstraction
6. **Sealed Classes** - Type-safe results
7. **Null Safety** - Kotlin null safety
8. **Immutability** - Data classes

---

**Dokumentasi ini membantu memahami struktur dan alur data aplikasi BeeMovie.**

