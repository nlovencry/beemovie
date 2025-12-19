# BeeMovie - Setup and Configuration Guide

## 🚀 Quick Start

### Step 1: Get Your OMDB API Key

1. Go to [OMDB API Key Registration](https://www.omdbapi.com/apikey.aspx)
2. Select **FREE** option (1,000 daily requests)
3. Enter your email address
4. Check your email and click the activation link
5. Copy your API key

### Step 2: Configure the API Key

Open this file:
```
app/src/main/java/com/example/beemovie/util/ApiConfig.kt
```

Replace `YOUR_API_KEY_HERE` with your actual API key:

```kotlin
object ApiConfig {
    const val OMDB_API_KEY = "your_actual_api_key_here"  // Replace this!
}
```

### Step 3: Sync and Build

1. Open the project in **Android Studio**
2. Click **File → Sync Project with Gradle Files**
3. Wait for sync to complete
4. Click **Build → Make Project** or press `Ctrl+F9`

### Step 4: Run the App

1. Connect an Android device or start an emulator
2. Click the **Run** button (green triangle) or press `Shift+F10`
3. Select your device
4. The app will install and launch automatically

## 📱 Testing the Application

### Test Scenario 1: Search Movies
1. Open the app (it starts on Home screen)
2. Type "Batman" in the search bar
3. Wait for results to load
4. You should see a grid of Batman movies

### Test Scenario 2: View Movie Details
1. Click on any movie from the search results
2. The detail screen will show:
   - Movie poster
   - Title, year, rating
   - Genre, runtime
   - Plot description
   - Director and actors

### Test Scenario 3: Add to Favorites
1. On the movie detail screen
2. Click the **"Add to Favorites"** button
3. You should see a toast message: "Added to favorites"
4. The button changes to **"Remove from Favorites"**

### Test Scenario 4: View Favorites
1. Click the **star icon** in bottom navigation
2. You should see all your favorited movies
3. Click any movie to view its details
4. Favorites persist even after closing the app

### Test Scenario 5: Create Playlist (Optional Feature)
1. Click the **playlist icon** in bottom navigation
2. Click the **+ (FAB)** button at bottom right
3. Enter playlist name (e.g., "Action Movies")
4. Enter description (optional)
5. Click **Create**
6. Your playlist appears in the list

## 🏗️ Project Structure Overview

```
app/src/main/java/com/example/beemovie/
│
├── data/                           # Data Layer (separated from UI)
│   ├── model/                      # Data models
│   │   ├── Movie.kt               # Movie entity (API + Room)
│   │   ├── Playlist.kt            # Playlist entity
│   │   ├── PlaylistMovieCrossRef.kt
│   │   └── PlaylistWithMovies.kt
│   │
│   ├── local/                      # Local database (Room)
│   │   ├── BeeMovieDatabase.kt    # Room database
│   │   └── dao/                    # Data Access Objects
│   │       ├── MovieDao.kt
│   │       └── PlaylistDao.kt
│   │
│   ├── remote/                     # Remote API (Retrofit)
│   │   ├── OmdbApiService.kt      # API endpoints
│   │   └── RetrofitClient.kt      # Retrofit instance
│   │
│   └── repository/                 # Repository (single source of truth)
│       ├── MovieRepository.kt      # Movie data operations
│       └── PlaylistRepository.kt   # Playlist data operations
│
├── ui/                             # UI Layer (separated from Data)
│   ├── fragment/                   # UI screens
│   │   ├── HomeFragment.kt        # Search movies
│   │   ├── MovieDetailFragment.kt # Movie details
│   │   ├── FavoritesFragment.kt   # Favorite movies
│   │   └── PlaylistsFragment.kt   # Playlists management
│   │
│   ├── adapter/                    # RecyclerView adapters
│   │   ├── MovieAdapter.kt
│   │   └── PlaylistAdapter.kt
│   │
│   └── viewmodel/                  # Business logic
│       ├── HomeViewModel.kt
│       ├── MovieDetailViewModel.kt
│       ├── FavoritesViewModel.kt
│       └── PlaylistViewModel.kt
│
├── util/                           # Utility classes
│   └── ApiConfig.kt               # API configuration
│
└── MainActivity.kt                 # Main activity with navigation
```

## 🔧 Troubleshooting

### Problem: "Unresolved reference: databinding"
**Solution:** Sync Gradle files
- Click **File → Sync Project with Gradle Files**
- Wait for completion
- ViewBinding classes will be auto-generated

### Problem: "API key not working"
**Solution:** 
1. Check if you activated your key via email
2. Make sure you replaced the API key in `ApiConfig.kt`
3. Rebuild the project: **Build → Rebuild Project**

### Problem: "No internet connection"
**Solution:**
1. Check device/emulator has internet access
2. For emulator, try restarting it
3. Check AndroidManifest.xml has `INTERNET` permission (it should)

### Problem: "App crashes on launch"
**Solution:**
1. Check Logcat for error messages
2. Make sure minimum SDK is 24 (Android 7.0)
3. Clean and rebuild: **Build → Clean Project** then **Build → Rebuild Project**

### Problem: "Movies not loading"
**Solution:**
1. Verify API key is correct
2. Check internet connection
3. Try searching for "Batman" or "Spider" (popular movies)
4. Check Logcat for API errors

## 📊 Key Technologies

- **Language**: Kotlin 2.0.21
- **Database**: Room 2.6.1
- **Networking**: Retrofit 2.9.0 + OkHttp 4.11.0
- **Image Loading**: Glide 4.16.0
- **Architecture**: MVVM + Repository Pattern
- **Async**: Coroutines 1.7.3
- **UI**: ViewBinding + Material Design 3

## 🎯 Features Checklist

### Core Requirements ✅
- [x] Home screen with search functionality
- [x] Movie list display
- [x] Movie detail screen
- [x] Favorite button to save movies
- [x] Favorites screen showing saved movies
- [x] Room database for local storage
- [x] OMDB API integration
- [x] MVVM architecture
- [x] Kotlin implementation

### Creative Features ✅
- [x] Playlist system (organize movies into collections)
- [x] Many-to-many relationship (movies in multiple playlists)
- [x] Clean separation of Data and UI layers
- [x] Repository pattern for data abstraction
- [x] LiveData for reactive UI
- [x] Material Design components

## 📱 Minimum Requirements

- **Android Version**: 7.0 (Nougat) - API Level 24
- **Target Version**: Android 14 - API Level 36
- **Internet**: Required for searching and loading movies
- **Storage**: ~20MB for app + cache

## 📝 Additional Notes

1. **API Limits**: Free OMDB API key has 1,000 requests/day limit
2. **Data Persistence**: Favorites are stored locally and persist across app restarts
3. **Offline Mode**: Can view favorited movies offline (if details were loaded before)
4. **Image Caching**: Glide automatically caches movie posters

## 🎓 Learning Outcomes

This project demonstrates:
- ✅ Clean Architecture with clear layer separation
- ✅ MVVM pattern implementation
- ✅ Room database with relationships
- ✅ RESTful API integration
- ✅ Coroutines for async operations
- ✅ LiveData for reactive programming
- ✅ ViewBinding for type-safe views
- ✅ RecyclerView with DiffUtil
- ✅ Material Design 3 implementation
- ✅ Repository pattern for data management

## 📄 License

This is a portfolio/educational project.

## 🤝 Support

If you encounter any issues:
1. Check this setup guide
2. Review the troubleshooting section
3. Check Android Studio's Logcat for error messages
4. Ensure all dependencies are properly synced

---

**Happy Coding! 🚀**

