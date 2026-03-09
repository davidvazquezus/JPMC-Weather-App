package com.weather.app.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

// Extension property to create a single DataStore instance per application
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "weather_prefs")

/**
 * Helper class to read/write app preferences using Jetpack DataStore.
 * DataStore is the modern, coroutine-friendly replacement for SharedPreferences.
 */
@Singleton
class WeatherPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val LAST_CITY_KEY = stringPreferencesKey("last_searched_city")
    }

    /** Returns the last city name the user searched for, or null if none. */
    suspend fun getLastCity(): String? {
        return context.dataStore.data
            .map { prefs -> prefs[LAST_CITY_KEY] }
            .firstOrNull()
    }

    /** Persists [cityName] as the most recently searched city. */
    suspend fun saveLastCity(cityName: String) {
        context.dataStore.edit { prefs ->
            prefs[LAST_CITY_KEY] = cityName
        }
    }
}
