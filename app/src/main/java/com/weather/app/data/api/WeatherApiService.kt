package com.weather.app.data.api

import com.weather.app.data.model.GeocodingResponse
import com.weather.app.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit interface defining all OpenWeatherMap API endpoints used in this app.
 * Suspend functions allow calling within Kotlin Coroutines.
 */
interface WeatherApiService {

    /**
     * Fetch current weather by geographic coordinates (preferred method per API docs).
     * @param lat Latitude
     * @param lon Longitude
     * @param apiKey OpenWeatherMap API key
     * @param units "imperial" = Fahrenheit, "metric" = Celsius, "standard" = Kelvin
     */
    @GET("data/2.5/weather")
    suspend fun getWeatherByCoordinates(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "imperial"
    ): WeatherResponse

    /**
     * Geocoding API: convert city name to lat/lon coordinates.
     * Returns a list; first result is the best match.
     * @param cityName City name (optionally with state code and country code)
     * @param limit Max number of results (we only need 1)
     * @param apiKey OpenWeatherMap API key
     */
    @GET("geo/1.0/direct")
    suspend fun getCoordinatesByCity(
        @Query("q") cityName: String,
        @Query("limit") limit: Int = 1,
        @Query("appid") apiKey: String
    ): List<GeocodingResponse>

    /**
     * Reverse geocoding: convert lat/lon back to a human-readable city name.
     * Used when displaying weather for the user's detected GPS location.
     */
    @GET("geo/1.0/reverse")
    suspend fun getCityByCoordinates(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("limit") limit: Int = 1,
        @Query("appid") apiKey: String
    ): List<GeocodingResponse>
}
