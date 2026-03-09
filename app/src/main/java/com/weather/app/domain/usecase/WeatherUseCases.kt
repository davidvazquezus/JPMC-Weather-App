package com.weather.app.domain.usecase

import com.weather.app.domain.model.Weather
import com.weather.app.domain.repository.WeatherRepository
import com.weather.app.util.Result
import javax.inject.Inject

/**
 * Use case for searching weather by city name.
 * Encapsulates the business rule: trim and validate input before calling the repository.
 */
class GetWeatherByCityUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String): Result<Weather> {
        val trimmedCity = cityName.trim()
        if (trimmedCity.isBlank()) {
            return Result.Error("Please enter a city name.")
        }
        if (trimmedCity.length < 2) {
            return Result.Error("City name must be at least 2 characters.")
        }
        return repository.getWeatherByCity(trimmedCity)
    }
}

/**
 * Use case for fetching weather by GPS coordinates.
 */
class GetWeatherByLocationUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(lat: Double, lon: Double): Result<Weather> {
        return repository.getWeatherByCoordinates(lat, lon)
    }
}

/**
 * Use case for retrieving the last searched city from persistent storage.
 */
class GetLastSearchedCityUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(): String? {
        return repository.getLastSearchedCity()
    }
}

/**
 * Use case for saving the last searched city to persistent storage.
 */
class SaveLastSearchedCityUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String) {
        repository.saveLastSearchedCity(cityName)
    }
}
