package com.weather.app.data

import com.weather.app.data.model.*
import com.weather.app.util.toDomainModel
import org.junit.Assert.*
import org.junit.Test

class WeatherMapperTest {

    private fun buildFakeResponse(
        cityName: String = "Columbus",
        country: String = "US",
        temp: Double = 72.0,
        iconCode: String = "01d",
        description: String = "clear sky"
    ) = WeatherResponse(
        coord = Coord(lon = -83.0, lat = 40.0),
        weather = listOf(
            WeatherDescription(id = 800, main = "Clear", description = description, icon = iconCode)
        ),
        main = MainWeather(
            temp = temp, feelsLike = 70.0,
            tempMin = 65.0, tempMax = 78.0,
            pressure = 1013, humidity = 55
        ),
        visibility = 10000,
        wind = Wind(speed = 8.0, deg = 180),
        clouds = Clouds(all = 5),
        timestamp = 1700000000L,
        sys = Sys(country = country, sunrise = 1700010000L, sunset = 1700050000L),
        timezone = -18000,
        cityName = cityName,
        statusCode = 200
    )

    @Test
    fun `toDomainModel maps cityName correctly`() {
        val domain = buildFakeResponse(cityName = "Columbus").toDomainModel()
        assertEquals("Columbus", domain.cityName)
    }

    @Test
    fun `toDomainModel maps temperature correctly`() {
        val domain = buildFakeResponse(temp = 72.5).toDomainModel()
        assertEquals(72.5, domain.temperatureF, 0.01)
    }

    @Test
    fun `toDomainModel capitalizes description`() {
        val domain = buildFakeResponse(description = "light rain").toDomainModel()
        assertEquals("Light rain", domain.description)
    }

    @Test
    fun `iconUrl is correctly constructed`() {
        val domain = buildFakeResponse(iconCode = "10d").toDomainModel()
        assertEquals("https://openweathermap.org/img/wn/10d@2x.png", domain.iconUrl)
    }

    @Test
    fun `windDirection converts degrees to compass bearing`() {
        val domain = buildFakeResponse().toDomainModel() // windDeg = 180
        assertEquals("S", domain.windDirection)
    }

    @Test
    fun `displayTemp formats correctly`() {
        val domain = buildFakeResponse(temp = 72.9).toDomainModel()
        assertEquals("72°F", domain.displayTemp)
    }

    @Test
    fun `handles null country gracefully`() {
        val response = buildFakeResponse()
            .copy(sys = Sys(country = null, sunrise = 0L, sunset = 0L))
        val domain = response.toDomainModel()
        assertEquals("", domain.country)
    }

    @Test
    fun `handles empty weather list gracefully`() {
        val response = buildFakeResponse().copy(weather = emptyList())
        val domain = response.toDomainModel()
        assertEquals("", domain.description)
        assertEquals("01d", domain.iconCode) // default fallback
    }
}
