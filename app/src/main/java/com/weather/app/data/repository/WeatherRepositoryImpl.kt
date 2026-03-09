package com.weather.app.data.repository

import com.weather.app.BuildConfig
import com.weather.app.data.api.WeatherApiService
import com.weather.app.domain.model.Weather
import com.weather.app.domain.repository.WeatherRepository
import com.weather.app.util.Result
import com.weather.app.util.WeatherPreferences
import com.weather.app.util.toDomainModel
import javax.inject.Inject

/**
 * Concrete implementation of [WeatherRepository].
 * Responsible for coordinating between the network API and local DataStore.
 *
 * Injected via Hilt - the interface binding is declared in NetworkModule.
 */
class WeatherRepositoryImpl @Inject constructor(
    private val apiService: WeatherApiService,
    private val preferences: WeatherPreferences
) : WeatherRepository {

    private val apiKey = BuildConfig.WEATHER_API_KEY

    /**
     * Geocodes the city name to coordinates first, then fetches weather.
     * Returns [Result.Error] with a user-friendly message on any failure.
     */
    override suspend fun getWeatherByCity(cityName: String): Result<Weather> {
        return try {
            // Step 1: Geocode city name -> coordinates
            val geoResults = apiService.getCoordinatesByCity(
                cityName = cityName,
                apiKey = apiKey
            )

            if (geoResults.isEmpty()) {
                return Result.Error("City \"$cityName\" not found. Please check the spelling and try again.")
            }

            val geoLocation = geoResults.first()

            // Step 2: Fetch weather using coordinates (preferred by OpenWeatherMap)
            getWeatherByCoordinates(geoLocation.lat, geoLocation.lon)

        } catch (e: retrofit2.HttpException) {
            Result.Error(parseHttpError(e.code()), e)
        } catch (e: java.net.UnknownHostException) {
            Result.Error("No internet connection. Please check your network and try again.", e)
        } catch (e: java.net.SocketTimeoutException) {
            Result.Error("Request timed out. Please try again.", e)
        } catch (e: Exception) {
            Result.Error("An unexpected error occurred: ${e.localizedMessage}", e)
        }
    }

    override suspend fun getWeatherByCoordinates(lat: Double, lon: Double): Result<Weather> {
        return try {
            val response = apiService.getWeatherByCoordinates(
                lat = lat,
                lon = lon,
                apiKey = apiKey
            )
            Result.Success(response.toDomainModel())
        } catch (e: retrofit2.HttpException) {
            Result.Error(parseHttpError(e.code()), e)
        } catch (e: java.net.UnknownHostException) {
            Result.Error("No internet connection. Please check your network and try again.", e)
        } catch (e: java.net.SocketTimeoutException) {
            Result.Error("Request timed out. Please try again.", e)
        } catch (e: Exception) {
            Result.Error("An unexpected error occurred: ${e.localizedMessage}", e)
        }
    }

    override suspend fun getLastSearchedCity(): String? {
        return preferences.getLastCity()
    }

    override suspend fun saveLastSearchedCity(cityName: String) {
        preferences.saveLastCity(cityName)
    }

    /**
     * Translates HTTP status codes into user-friendly error messages.
     */
    private fun parseHttpError(code: Int): String = when (code) {
        401 -> "Invalid API key. Please check your configuration."
        404 -> "Weather data not found for this location."
        429 -> "Too many requests. Please wait a moment and try again."
        in 500..599 -> "Weather service is temporarily unavailable. Please try again later."
        else -> "Network error (code $code). Please try again."
    }
}
