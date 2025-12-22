package com.example.beemovie.util

import android.util.Log

/**
 * API Configuration
 *
 * IMPORTANT: Replace with your own OMDB API key
 * Get your free API key from: https://www.omdbapi.com/apikey.aspx
 *
 * Steps to get API key:
 * 1. Go to https://www.omdbapi.com/apikey.aspx
 * 2. Select the FREE option (1,000 daily limit)
 * 3. Enter your email
 * 4. Check your email and click activation link
 * 5. Copy your API key and paste it below
 */
object ApiConfig {
    // ✅ API Key configured!
    const val OMDB_API_KEY = "9a1f20"

    /**
     * Check if API key is configured
     */
    fun isApiKeyConfigured(): Boolean {
        val isConfigured = OMDB_API_KEY != "YOUR_API_KEY_HERE" && OMDB_API_KEY.isNotEmpty()
        if (!isConfigured) {
            Log.e("ApiConfig", "⚠️ API KEY NOT CONFIGURED! Please set your OMDB API key in ApiConfig.kt")
            Log.e("ApiConfig", "Get your free API key from: https://www.omdbapi.com/apikey.aspx")
        }
        return isConfigured
    }

    /**
     * Get API key with validation
     */
    fun getApiKey(): String {
        if (!isApiKeyConfigured()) {
            throw IllegalStateException(
                "OMDB API key is not configured. " +
                "Please get your free API key from https://www.omdbapi.com/apikey.aspx " +
                "and update it in ApiConfig.kt"
            )
        }
        return OMDB_API_KEY
    }
}

