# ⚠️ PENTING: KONFIGURASI API KEY

## Langkah-langkah Setup (Bahasa Indonesia)

### 1. Dapatkan API Key GRATIS dari OMDB

1. Buka browser dan kunjungi: https://www.omdbapi.com/apikey.aspx
2. Pilih opsi **FREE** (1,000 request per hari - cukup untuk development)
3. Masukkan email Anda
4. Klik tombol untuk request API key
5. **Cek email Anda** - akan ada link aktivasi
6. **Klik link aktivasi** di email
7. Setelah aktivasi, API key Anda akan ditampilkan

### 2. Masukkan API Key ke Aplikasi

Buka file ini di Android Studio:
```
app/src/main/java/com/example/beemovie/util/ApiConfig.kt
```

Ganti `YOUR_API_KEY_HERE` dengan API key yang Anda dapatkan:

**SEBELUM:**
```kotlin
object ApiConfig {
    const val OMDB_API_KEY = "YOUR_API_KEY_HERE"
}
```

**SESUDAH:**
```kotlin
object ApiConfig {
    const val OMDB_API_KEY = "a1b2c3d4"  // Contoh, ganti dengan API key Anda
}
```

### 3. Sync dan Build Project

1. Di Android Studio, klik menu **File → Sync Project with Gradle Files**
2. Tunggu sampai selesai (ada notifikasi di bawah)
3. Klik **Build → Make Project** atau tekan `Ctrl+F9`
4. Tunggu sampai build selesai

### 4. Jalankan Aplikasi

1. Hubungkan HP Android atau jalankan emulator
2. Klik tombol **Run** (segitiga hijau) atau tekan `Shift+F10`
3. Pilih device Anda
4. Aplikasi akan terinstall dan berjalan otomatis

## Cara Test Aplikasi

1. **Cari Film**: Ketik "Batman" di kolom pencarian
2. **Lihat Detail**: Klik salah satu film
3. **Tambah Favorit**: Klik tombol "Add to Favorites"
4. **Lihat Favorit**: Klik ikon bintang di navigation bawah

## Jika Ada Masalah

### Masalah: Film tidak muncul saat search
**Solusi:**
- Pastikan API key sudah benar
- Pastikan HP/emulator terkoneksi internet
- Coba search kata lain seperti "Spider" atau "Avengers"

### Masalah: "Unresolved reference" errors
**Solusi:**
- Klik **File → Sync Project with Gradle Files**
- Tunggu sampai selesai
- Jika masih error, klik **Build → Clean Project**, lalu **Build → Rebuild Project**

### Masalah: API key tidak bekerja
**Solusi:**
- Pastikan sudah klik link aktivasi di email
- Coba copy-paste API key lagi dengan hati-hati
- Pastikan tidak ada spasi di awal atau akhir API key

---

## Setup Steps (English)

### 1. Get FREE API Key from OMDB

1. Visit: https://www.omdbapi.com/apikey.aspx
2. Select **FREE** option (1,000 requests/day - perfect for development)
3. Enter your email
4. Submit the request
5. **Check your email** for activation link
6. **Click the activation link**
7. Your API key will be displayed after activation

### 2. Configure API Key in App

Open this file in Android Studio:
```
app/src/main/java/com/example/beemovie/util/ApiConfig.kt
```

Replace `YOUR_API_KEY_HERE` with your actual API key:

**BEFORE:**
```kotlin
object ApiConfig {
    const val OMDB_API_KEY = "YOUR_API_KEY_HERE"
}
```

**AFTER:**
```kotlin
object ApiConfig {
    const val OMDB_API_KEY = "a1b2c3d4"  // Example, use your actual key
}
```

### 3. Sync and Build Project

1. In Android Studio, click **File → Sync Project with Gradle Files**
2. Wait for completion
3. Click **Build → Make Project** or press `Ctrl+F9`
4. Wait for build to finish

### 4. Run the App

1. Connect Android device or start emulator
2. Click **Run** button (green triangle) or press `Shift+F10`
3. Select your device
4. App will install and launch automatically

## Testing the App

1. **Search Movies**: Type "Batman" in search bar
2. **View Details**: Click any movie
3. **Add Favorite**: Click "Add to Favorites" button
4. **View Favorites**: Click star icon in bottom navigation

---

## ⚡ Quick Reference

**API Key Location:**
```
app/src/main/java/com/example/beemovie/util/ApiConfig.kt
```

**OMDB Website:**
```
https://www.omdbapi.com/apikey.aspx
```

**Need Help?**
- Check SETUP_GUIDE.md for detailed troubleshooting
- Check Android Studio's Logcat for error messages

