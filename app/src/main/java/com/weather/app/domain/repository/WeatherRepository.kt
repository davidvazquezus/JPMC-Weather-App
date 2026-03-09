package com.weather.app.domain.repository

import com.weather.app.domain.model.Weather
import com.weather.app.util.Result

/**
 * Domain-layer repository interface.
 * The ViewModel depends on this abstraction, NOT on the concrete implementation.
 * This makes the ViewModel easily testable via mocking.
 */
interface WeatherRepository {

    /**
     * Fetch weather for a given city name.
     * Internally geocodes the city name first, then fetches weather by coordinates.
     */
    suspend fun getWeatherByCity(cityName: String): Result<Weather>

    /**
     * Fetch weather by geographic coordinates.
     * Used when the user grants location permission.
     */
    suspend fun getWeatherByCoordinates(lat: Double, lon: Double): Result<Weather>

    /**
     * Retrieve the last searched city from persistent storage.
     * Returns null if no city has been searched yet.
     */
    suspend fun getLastSearchedCity(): String?

    /**
     * Persist the last searched city name for auto-loading on next launch.
     */
    suspend fun saveLastSearchedCity(cityName: String)
}
