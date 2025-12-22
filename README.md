# BeeMovie - Movie Catalog Android Application

A modern Android application for browsing and managing your favorite movies using the OMDB API.

## 🎯 Features

### Core Features
1. **Home Screen (Halaman Utama)**
   - **Auto-load popular movies** on startup (NEW! ✨)
   - Search bar for finding specific movies
   - Grid layout displaying movie results (2 columns)
   - Random popular categories: Batman, Marvel, Star Wars, Avengers
   - Click on any movie to view details

2. **Movie Detail Screen (Halaman Detail)**
   - Comprehensive movie information including:
     - Poster image
     - Title, year, rating
     - Genre, runtime
     - Plot/synopsis
     - Director and cast
   - Favorite button to save movies to local database

3. **Favorites Screen (Halaman Favorit)**
   - List of all favorited movies
   - Persisted in local Room database
   - Grid layout for easy browsing

### Creative Feature (Optional)
4. **Playlists**
   - Create custom playlists to organize movies
   - Add favorite movies to multiple playlists
   - Manage playlists (create, delete)
   - Demonstrates many-to-many relationship in Room database

## 🏗️ Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture with clear separation of concerns:

```
├── data/
│   ├── model/          # Data classes (Movie, Playlist, etc.)
│   ├── local/          # Room database and DAOs
│   │   ├── dao/        # Data Access Objects
│   │   └── BeeMovieDatabase.kt
│   ├── remote/         # Retrofit API service
│   │   ├── OmdbApiService.kt
│   │   └── RetrofitClient.kt
│   └── repository/     # Repository pattern (single source of truth)
│       ├── MovieRepository.kt
│       └── PlaylistRepository.kt
│
└── ui/
    ├── fragment/       # UI screens
    │   ├── HomeFragment.kt
    │   ├── MovieDetailFragment.kt
    │   ├── FavoritesFragment.kt
    │   └── PlaylistsFragment.kt
    ├── adapter/        # RecyclerView adapters
    │   ├── MovieAdapter.kt
    │   └── PlaylistAdapter.kt
    └── viewmodel/      # ViewModels for business logic
        ├── HomeViewModel.kt
        ├── MovieDetailViewModel.kt
        ├── FavoritesViewModel.kt
        └── PlaylistViewModel.kt
```

## 🛠️ Technologies Used

- **Language**: Kotlin
- **Database**: Room (SQLite wrapper)
- **API**: OMDB API (https://www.omdbapi.com/)
- **Networking**: Retrofit + OkHttp
- **Image Loading**: Glide
- **Architecture**: MVVM + Repository Pattern
- **UI Components**:
  - ViewBinding
  - Material Design Components
  - RecyclerView with DiffUtil
  - LiveData for reactive UI
  - Coroutines for async operations

## 📱 Setup Instructions

### ⚠️ IMPORTANT: API Key Required!

**The app will NOT work without a valid OMDB API key!**

If you see "list movie tidak muncul" (movie list not showing), it's because the API key is not configured yet.

### 1. Get OMDB API Key (FREE)
1. Visit [https://www.omdbapi.com/apikey.aspx](https://www.omdbapi.com/apikey.aspx)
2. Select **FREE** plan (1,000 requests/day)
3. Enter your email address
4. Check your email and **click the activation link**
5. Copy your API key (format: `abc12345`)

### 2. Configure API Key
Open this file: `app/src/main/java/com/example/beemovie/util/ApiConfig.kt`

Change this line:
```kotlin
const val OMDB_API_KEY = "YOUR_API_KEY_HERE"  // ❌ Won't work!
```

To (replace with YOUR actual API key):
```kotlin
const val OMDB_API_KEY = "abc12345"  // ✅ Your real API key
```

### 3. Build and Run
1. Open the project in Android Studio
2. **Build > Rebuild Project**
3. Run on an emulator or physical device (Android 7.0+ / API 24+)

### 4. Test the App
1. Open Home tab
2. Type "batman" in the search box (minimum 3 characters)
3. Wait 2-3 seconds
4. Movie list should appear! 🎉

---

### 🔍 Troubleshooting

**Problem: List movie tidak muncul?**

**Check these files for detailed solutions:**
- `TROUBLESHOOTING_LIST_TIDAK_MUNCUL.md` - Complete troubleshooting guide
- `STATUS_PERBAIKAN.md` - Status of improvements
- `UPDATE_API_KEY.md` - Quick API key update guide

**Quick checks:**
1. ✅ API key activated via email?
2. ✅ No typos in API key?
3. ✅ Rebuild project after updating API key?
4. ✅ Typed at least 3 characters in search?
5. ✅ Internet connection working?

**View Logcat for debugging:**
```
Filter: "HomeViewModel" or "MovieRepository"
```

You should see:
```
D/HomeViewModel: Searching movies with query: batman
D/MovieRepository: API Response: code=200, isSuccessful=true
D/MovieRepository: Success: Found 10 movies
```

## 📊 Database Structure

### Movie Entity
- Stores movie information and favorite status
- Primary key: `imdbId`
- Tracks `isFavorite` and `favoritedAt` timestamp

### Playlist Entity (Optional Feature)
- Stores playlist metadata
- Auto-generated ID
- Tracks creation and update timestamps

### PlaylistMovieCrossRef
- Junction table for many-to-many relationship
- Links playlists to movies
- Allows a movie to be in multiple playlists

## 🎨 UI Features

- **Material Design 3** components
- **Dark theme** support
- **Bottom Navigation** for easy screen switching
- **Grid Layout** for movie browsing
- **Smooth animations** and transitions
- **Loading states** and error handling
- **Empty state** messages

## 🔄 Data Flow

1. **Search Movies**:
   - User types in search bar → ViewModel → Repository → API call → Display results

2. **View Details**:
   - Click movie → Fetch from API → Cache in database → Display details

3. **Toggle Favorite**:
   - Click favorite button → Update database → Reflect in UI immediately

4. **View Favorites**:
   - Navigate to Favorites → Query database → Display with LiveData

## 🧪 Testing the App

1. **Search**: Type "Batman" to see movie results
2. **Details**: Click any movie to view full details
3. **Favorite**: Click the favorite button to save a movie
4. **View Favorites**: Go to Favorites tab to see saved movies
5. **Playlists**: Create a playlist and organize your movies

## 📝 Notes

- The app requires an active internet connection to search and fetch movie details
- Favorite movies are stored locally and persist across app restarts
- The OMDB API free tier has a limit of 1,000 requests per day
- All data operations are performed on background threads using Coroutines

## 🎓 Learning Points

This project demonstrates:
- Clean Architecture with MVVM pattern
- Separation of Data and UI layers
- Repository pattern for data abstraction
- Room database with relationships
- Retrofit for REST API integration
- LiveData for reactive programming
- Coroutines for async operations
- ViewBinding for type-safe view access
- RecyclerView with DiffUtil for efficient lists
- Material Design implementation

## 👨‍💻 Developer

Created as a portfolio project to showcase modern Android development practices.

## 📄 License

This project is for educational and portfolio purposes.

