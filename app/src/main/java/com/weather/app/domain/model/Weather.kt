package com.weather.app.domain.model

/**
 * Domain model representing weather data shown to the user.
 * This is intentionally decoupled from the API response model (WeatherResponse)
 * so that API changes don't propagate through the entire app.
 */
data class Weather(
    val cityName: String,
    val country: String,
    val temperatureF: Double,       // Fahrenheit (imperial)
    val feelsLikeF: Double,
    val tempMinF: Double,
    val tempMaxF: Double,
    val humidity: Int,              // percentage
    val pressure: Int,              // hPa
    val windSpeed: Double,          // mph (imperial)
    val windDegrees: Int,
    val description: String,        // e.g. "light rain"
    val iconCode: String,           // e.g. "10d" - used to build icon URL
    val visibility: Int,            // metres
    val cloudiness: Int,            // percentage
    val sunrise: Long,              // Unix UTC timestamp
    val sunset: Long,               // Unix UTC timestamp
    val timezone: Int               // Shift from UTC in seconds
) {
    /** Full URL to the weather condition icon (2x resolution). */
    val iconUrl: String
        get() = "https://openweathermap.org/img/wn/${iconCode}@2x.png"

    /** Temperature rounded for display. */
    val displayTemp: String
        get() = "${temperatureF.toInt()}°F"

    /** Wind direction as a compass bearing string (N, NE, E, etc.) */
    val windDirection: String
        get() {
            val directions = listOf("N","NNE","NE","ENE","E","ESE","SE","SSE",
                "S","SSW","SW","WSW","W","WNW","NW","NNW")
            val index = ((windDegrees + 11.25) / 22.5).toInt() % 16
            return directions[index]
        }
}
