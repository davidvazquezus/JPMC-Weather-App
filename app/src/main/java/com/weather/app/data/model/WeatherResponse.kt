package com.weather.app.data.model

import com.google.gson.annotations.SerializedName

/**
 * Root response from OpenWeatherMap /data/2.5/weather endpoint.
 * Field names match the API JSON keys via @SerializedName.
 */
data class WeatherResponse(
    @SerializedName("coord") val coord: Coord,
    @SerializedName("weather") val weather: List<WeatherDescription>,
    @SerializedName("main") val main: MainWeather,
    @SerializedName("visibility") val visibility: Int?,
    @SerializedName("wind") val wind: Wind,
    @SerializedName("clouds") val clouds: Clouds?,
    @SerializedName("dt") val timestamp: Long,
    @SerializedName("sys") val sys: Sys,
    @SerializedName("timezone") val timezone: Int,
    @SerializedName("name") val cityName: String,
    @SerializedName("cod") val statusCode: Int
)

data class Coord(
    @SerializedName("lon") val lon: Double,
    @SerializedName("lat") val lat: Double
)

data class WeatherDescription(
    @SerializedName("id") val id: Int,
    @SerializedName("main") val main: String,
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

data class MainWeather(
    @SerializedName("temp") val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    @SerializedName("temp_min") val tempMin: Double,
    @SerializedName("temp_max") val tempMax: Double,
    @SerializedName("pressure") val pressure: Int,
    @SerializedName("humidity") val humidity: Int
)

data class Wind(
    @SerializedName("speed") val speed: Double,
    @SerializedName("deg") val deg: Int?
)

data class Clouds(
    @SerializedName("all") val all: Int
)

data class Sys(
    @SerializedName("country") val country: String?,
    @SerializedName("sunrise") val sunrise: Long,
    @SerializedName("sunset") val sunset: Long
)

// ---- Geocoding API response ----

/**
 * Response item from OpenWeatherMap Geocoding API.
 * Used to convert city name -> lat/lon.
 */
data class GeocodingResponse(
    @SerializedName("name") val name: String,
    @SerializedName("lat") val lat: Double,
    @SerializedName("lon") val lon: Double,
    @SerializedName("country") val country: String,
    @SerializedName("state") val state: String?
)
