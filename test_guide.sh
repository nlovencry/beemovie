#!/bin/bash
# Quick Test Script for BeeMovie App
# This script helps you test the API after setting up your API key

echo "=================================="
echo "🎬 BeeMovie - Quick Test Guide"
echo "=================================="
echo ""

echo "📋 Test Checklist:"
echo ""
echo "1. ✅ API Key Configuration"
echo "   File: app/src/main/java/com/example/beemovie/util/ApiConfig.kt"
echo "   Status: Check if OMDB_API_KEY is filled"
echo ""

echo "2. 🔨 Build Project"
echo "   Run: Build > Rebuild Project"
echo "   Or: gradlew clean build"
echo ""

echo "3. 📱 Run Application"
echo "   Launch on device/emulator"
echo ""

echo "4. 🔍 Test Search Feature"
echo "   - Go to Home tab"
echo "   - Type 'batman' in search box"
echo "   - Wait 2-3 seconds"
echo "   - Expected: List of Batman movies appears"
echo ""

echo "5. 🎯 Test Movie Detail"
echo "   - Click on any movie card"
echo "   - Expected: Detail page opens with full info"
echo ""

echo "6. ⭐ Test Favorites"
echo "   - In detail page, click heart icon"
echo "   - Go to Favorites tab"
echo "   - Expected: Movie appears in favorites list"
echo ""

echo "=================================="
echo "📊 Check Logcat for:"
echo "=================================="
echo "✓ 'Searching movies with query: batman'"
echo "✓ 'API Response: code=200, isSuccessful=true'"
echo "✓ 'Success: Found X movies'"
echo ""
echo "❌ If you see errors:"
echo "   - 'API KEY NOT CONFIGURED' -> Update ApiConfig.kt"
echo "   - 'Invalid API key' -> Check if key is activated via email"
echo "   - 'Request limit reached' -> Wait 24 hours or get new key"
echo ""

echo "=================================="
echo "🎉 Happy Testing!"
echo "=================================="

