# Weather App - JPMC Android Coding Challenge

A weather app where users can search by city name or use GPS location.

## Tech Stack
- **Language:** Kotlin + Java
- **Architecture:** MVVM
- **UI:** Jetpack Compose
- **Networking:** Retrofit + Coroutines
- **DI:** Hilt
- **Tests:** JUnit + Mockito + Espresso

## Setup
1. Get a free API key at [openweathermap.org](https://openweathermap.org)
2. In `app/build.gradle`, replace `YOUR_API_KEY_HERE` with your key
3. Run the app in Android Studio

## Features
- Search weather by city name
- Auto-detect location via GPS
- Auto-load last searched city on launch
- Weather icons with caching
- Graceful error handling