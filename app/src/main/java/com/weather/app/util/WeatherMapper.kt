package com.weather.app.util

import com.weather.app.data.model.WeatherResponse
import com.weather.app.domain.model.Weather

/**
 * Extension function to map the raw API [WeatherResponse] to our clean [Weather] domain model.
 * Centralizing this mapping logic avoids duplication and makes API changes easy to handle.
 */
fun WeatherResponse.toDomainModel(): Weather {
    val weatherDesc = weather.firstOrNull()
    return Weather(
        cityName = cityName,
        country = sys.country ?: "",
        temperatureF = main.temp,
        feelsLikeF = main.feelsLike,
        tempMinF = main.tempMin,
        tempMaxF = main.tempMax,
        humidity = main.humidity,
        pressure = main.pressure,
        windSpeed = wind.speed,
        windDegrees = wind.deg ?: 0,
        description = weatherDesc?.description?.replaceFirstChar { it.uppercase() } ?: "",
        iconCode = weatherDesc?.icon ?: "01d",
        visibility = visibility ?: 0,
        cloudiness = clouds?.all ?: 0,
        sunrise = sys.sunrise,
        sunset = sys.sunset,
        timezone = timezone
    )
}
