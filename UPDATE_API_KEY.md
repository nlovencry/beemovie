# Update API Key - Quick Guide

## Setelah mendapat API key dari OMDB:

### Cara Update API Key:

1. Buka file: `app/src/main/java/com/example/beemovie/util/ApiConfig.kt`

2. Ganti baris ini:
```kotlin
const val OMDB_API_KEY = "YOUR_API_KEY_HERE"
```

Menjadi (contoh jika API key Anda adalah `a1b2c3d4`):
```kotlin
const val OMDB_API_KEY = "a1b2c3d4"
```

3. **Rebuild Project**: Menu > Build > Rebuild Project

4. **Run aplikasi** di device/emulator

5. **Test search**: Ketik "batman" atau "avengers" di search box

---

## Atau lebih mudah:

**Berikan API key Anda di chat**, saya akan update secara otomatis! ✨

---

Tanggal: December 19, 2025

