@echo off
REM BeeMovie App - Quick Setup Helper
REM This script helps you set up and test your BeeMovie app

echo ========================================
echo  BeeMovie App - Setup Helper
echo ========================================
echo.

echo [1] Check Current API Key Status
echo [2] Open OMDB Website to Get API Key
echo [3] Test Build Project
echo [4] Show Troubleshooting Guide
echo [5] Exit
echo.

set /p choice="Enter your choice (1-5): "

if "%choice%"=="1" goto check_api
if "%choice%"=="2" goto open_website
if "%choice%"=="3" goto test_build
if "%choice%"=="4" goto show_guide
if "%choice%"=="5" goto exit

:check_api
echo.
echo Checking API Key configuration...
echo.
findstr /C:"const val OMDB_API_KEY" "app\src\main\java\com\example\beemovie\util\ApiConfig.kt"
echo.
echo If you see "YOUR_API_KEY_HERE", you need to get an API key!
echo Visit: https://www.omdbapi.com/apikey.aspx
echo.
pause
goto menu

:open_website
echo.
echo Opening OMDB API website in your browser...
start https://www.omdbapi.com/apikey.aspx
echo.
echo Follow these steps:
echo 1. Select FREE (1,000 daily limit)
echo 2. Enter your email
echo 3. Check your email and click activation link
echo 4. Copy your API key
echo 5. Tell me your API key so I can update the code!
echo.
pause
goto menu

:test_build
echo.
echo Building project...
echo This may take a few minutes...
echo.
call gradlew clean build
echo.
if %ERRORLEVEL% EQU 0 (
    echo BUILD SUCCESS! Ready to run!
) else (
    echo BUILD FAILED! Check errors above.
)
echo.
pause
goto menu

:show_guide
echo.
echo ========================================
echo  Quick Troubleshooting Guide
echo ========================================
echo.
echo Problem: List movie tidak muncul
echo Root Cause: API key belum diset
echo.
echo Solution:
echo 1. Get API key from https://www.omdbapi.com/apikey.aspx
echo 2. Update ApiConfig.kt file
echo 3. Rebuild project
echo 4. Test by searching "batman"
echo.
echo For detailed guide, check:
echo - TROUBLESHOOTING_LIST_TIDAK_MUNCUL.md
echo - STATUS_PERBAIKAN.md
echo.
pause
goto menu

:menu
echo.
echo Press any key to return to menu...
pause > nul
cls
goto :eof

:exit
echo.
echo Thank you for using BeeMovie App Setup Helper!
echo.
pause
exit

