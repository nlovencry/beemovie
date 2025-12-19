# 🔧 BeeMovie - Troubleshooting Guide

## Common Issues & Solutions

---

## 🔴 Build Issues

### Issue: "Unresolved reference: databinding"

**Cause:** ViewBinding classes haven't been generated yet

**Solutions:**
1. Click **File → Sync Project with Gradle Files**
2. Wait for sync to complete (check bottom status bar)
3. If still failing:
   - **Build → Clean Project**
   - **Build → Rebuild Project**
   - Wait for completion

**Why:** ViewBinding generates classes from XML layouts during build process.

---

### Issue: "Unresolved reference: ActivityMainBinding"

**Cause:** Same as above - ViewBinding not generated

**Solutions:**
1. Check `build.gradle.kts` has:
   ```kotlin
   buildFeatures {
       viewBinding = true
   }
   ```
2. Sync and rebuild as above
3. Check XML layout file exists: `activity_main.xml`

---

### Issue: Gradle Sync Failed

**Cause:** Dependency resolution problems or internet issues

**Solutions:**
1. Check internet connection
2. Click **File → Invalidate Caches / Restart**
3. Select "Invalidate and Restart"
4. Wait for re-indexing
5. If still failing, check `gradle/libs.versions.toml` for typos

---

### Issue: "Plugin with id 'org.jetbrains.kotlin.kapt' not found"

**Cause:** Kapt plugin not applied in build.gradle

**Solution:**
Check `app/build.gradle.kts` has:
```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)  // This line
}
```

---

## 🔴 API Issues

### Issue: No movies showing when searching

**Cause 1:** API key not configured or invalid

**Solutions:**
1. Open `app/src/main/java/com/example/beemovie/util/ApiConfig.kt`
2. Check API key is not "YOUR_API_KEY_HERE"
3. Verify API key is activated (check email)
4. Try getting a new API key from https://www.omdbapi.com/apikey.aspx

**Cause 2:** No internet connection

**Solutions:**
1. Check device/emulator has internet
2. For emulator: Try restarting it
3. Check AndroidManifest.xml has:
   ```xml
   <uses-permission android:name="android.permission.INTERNET" />
   ```

**Cause 3:** API request limit reached (free tier = 1,000/day)

**Solution:**
- Wait 24 hours, or
- Get a new API key with different email

---

### Issue: "Too many requests" error

**Cause:** Exceeded daily API limit (1,000 requests)

**Solutions:**
1. Wait until next day (limit resets)
2. Use a different API key
3. Implement caching to reduce API calls (already done for details)

---

## 🔴 Database Issues

### Issue: Favorites not saving

**Cause:** Database not initialized properly

**Solutions:**
1. Check Logcat for database errors
2. Clear app data: Settings → Apps → BeeMovie → Clear Data
3. Reinstall app
4. Check Room dependencies in `build.gradle.kts`

---

### Issue: App crashes when opening Favorites

**Cause:** Room annotations processor (kapt) not running

**Solutions:**
1. Verify kapt plugin is applied
2. Check `@Entity`, `@Dao`, `@Database` annotations
3. Rebuild project
4. Check Logcat for specific error

---

## 🔴 UI Issues

### Issue: Bottom Navigation not showing

**Cause:** Layout not properly loaded

**Solutions:**
1. Check `activity_main.xml` exists
2. Verify `bottom_nav_menu.xml` exists in `res/menu/`
3. Clean and rebuild
4. Check fragment container is not covering navigation

---

### Issue: Images (posters) not loading

**Cause 1:** Glide not properly initialized

**Solutions:**
1. Check Glide dependency in `build.gradle.kts`
2. Sync Gradle
3. Rebuild project

**Cause 2:** Invalid image URLs from API

**Solution:**
- API returns "N/A" for some posters
- Placeholder image will show (ic_launcher_foreground)
- This is expected behavior

---

### Issue: RecyclerView not showing items

**Cause:** Adapter not set or data not observed

**Solutions:**
1. Check adapter is set: `recyclerView.adapter = movieAdapter`
2. Check LiveData is observed: `viewModel.movies.observe(...)`
3. Check LayoutManager is set
4. Add logs to verify data is being received

---

## 🔴 Fragment Issues

### Issue: Fragment not loading

**Cause:** Fragment transaction error

**Solutions:**
1. Check fragment is properly added:
   ```kotlin
   supportFragmentManager.beginTransaction()
       .replace(R.id.nav_host_fragment, fragment)
       .commit()
   ```
2. Verify container ID exists in layout
3. Check fragment class has default constructor

---

### Issue: Back button not working in detail fragment

**Cause:** Back stack not managed

**Solution:**
Add fragment to back stack:
```kotlin
.addToBackStack(null)
```

---

## 🔴 Runtime Issues

### Issue: App crashes on launch

**Cause:** Various possibilities

**Solutions:**
1. **Check Logcat** for crash reason:
   - Click "Logcat" tab in Android Studio
   - Filter by "Error" or "Fatal"
   - Read the stack trace
2. Common causes:
   - API key not set → Configure ApiConfig.kt
   - Missing permission → Check AndroidManifest.xml
   - Database error → Clear app data

---

### Issue: "NetworkOnMainThreadException"

**Cause:** Network call on UI thread

**Solution:**
- This shouldn't happen as we use Coroutines
- Check all repository functions use `suspend` keyword
- Verify ViewModels use `viewModelScope.launch`

---

### Issue: Memory leak warnings

**Cause:** ViewBinding not cleaned up

**Solution:**
Check fragments have:
```kotlin
override fun onDestroyView() {
    super.onDestroyView()
    _binding = null
}
```

---

## 🔴 Emulator Issues

### Issue: Emulator too slow

**Solutions:**
1. Use x86 system image (not ARM)
2. Increase RAM allocation:
   - AVD Manager → Edit → Show Advanced Settings
   - Increase RAM to 2048 MB or more
3. Enable hardware acceleration
4. Or use a physical device

---

### Issue: Emulator has no internet

**Solutions:**
1. Check host machine internet connection
2. Restart emulator
3. Try: Tools → AVD Manager → Wipe Data
4. Create new emulator

---

## 🔴 Performance Issues

### Issue: App is slow/laggy

**Solutions:**
1. Enable R8/ProGuard for release builds
2. Check for memory leaks (use Android Profiler)
3. Ensure RecyclerView uses ViewHolder pattern (already done)
4. Use pagination for long lists (future enhancement)

---

### Issue: Images loading slowly

**Cause:** Large image sizes from API

**Solution:**
- Glide already handles caching
- Images load from cache after first load
- Consider adding loading placeholders (already done)

---

## 🛠️ Debug Tools

### Using Logcat

```kotlin
// Add logs to debug:
Log.d("TAG", "Message: $variable")
Log.e("TAG", "Error: ${exception.message}")
```

**Filter Logcat:**
- Click dropdown → "No Filters"
- Or type tag name in search

---

### Using Android Profiler

1. Run app with debugger
2. Click "Profiler" tab at bottom
3. Monitor:
   - CPU usage
   - Memory usage
   - Network activity

---

### Database Inspector

1. Run app in debug mode
2. View → Tool Windows → App Inspection
3. Select "Database Inspector"
4. View tables and data in real-time

---

## 📋 Pre-Flight Checklist

Before asking for help, verify:

- [ ] API key is configured correctly
- [ ] Gradle sync completed successfully
- [ ] Project built without errors
- [ ] Internet connection working
- [ ] Correct Android version (API 24+)
- [ ] Checked Logcat for errors
- [ ] Tried Clean + Rebuild

---

## 🆘 Still Having Issues?

### Where to Look:

1. **Logcat** - Shows runtime errors and logs
2. **Build Output** - Shows compilation errors
3. **Event Log** - Shows Gradle sync issues

### What to Check:

1. Error message text
2. Stack trace
3. Line number where error occurs
4. Which file has the error

### Steps to Debug:

1. Read the error message carefully
2. Check the specific file and line number
3. Compare with working examples in other files
4. Search error message on Google
5. Check official Android documentation

---

## 📚 Useful Resources

- **Android Documentation**: https://developer.android.com/
- **Kotlin Docs**: https://kotlinlang.org/docs/home.html
- **Room Guide**: https://developer.android.com/training/data-storage/room
- **Retrofit Guide**: https://square.github.io/retrofit/
- **OMDB API**: https://www.omdbapi.com/

---

## 💡 Pro Tips

1. **Always check Logcat first** - Most errors are logged there
2. **Use breakpoints** - Debug mode helps find issues
3. **Clean build** - Solves many mysterious issues
4. **Restart IDE** - Sometimes Android Studio needs a restart
5. **Update dependencies** - Keep libraries up to date

---

**Remember:** Most issues can be solved by:
1. Clean Project
2. Rebuild Project
3. Invalidate Caches and Restart
4. Check Logcat for errors

**Good luck! 🍀**

