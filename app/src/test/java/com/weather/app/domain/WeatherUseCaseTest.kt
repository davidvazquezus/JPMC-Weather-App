package com.weather.app.domain

import com.weather.app.domain.model.Weather
import com.weather.app.domain.repository.WeatherRepository
import com.weather.app.domain.usecase.GetWeatherByCityUseCase
import com.weather.app.domain.usecase.SaveLastSearchedCityUseCase
import com.weather.app.util.Result
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

class WeatherUseCaseTest {

    private val repository: WeatherRepository = mock()
    private lateinit var getWeatherByCityUseCase: GetWeatherByCityUseCase
    private lateinit var saveLastSearchedCityUseCase: SaveLastSearchedCityUseCase

    private val fakeWeather = Weather(
        cityName = "Columbus", country = "US",
        temperatureF = 72.0, feelsLikeF = 70.0,
        tempMinF = 65.0, tempMaxF = 78.0,
        humidity = 55, pressure = 1013,
        windSpeed = 8.0, windDegrees = 180,
        description = "Clear sky", iconCode = "01d",
        visibility = 10000, cloudiness = 5,
        sunrise = 1700000000L, sunset = 1700040000L,
        timezone = -18000
    )

    @Before
    fun setUp() {
        getWeatherByCityUseCase = GetWeatherByCityUseCase(repository)
        saveLastSearchedCityUseCase = SaveLastSearchedCityUseCase(repository)
    }

    @Test
    fun `blank city name returns error without calling repository`() = runTest {
        val result = getWeatherByCityUseCase("   ")
        assertTrue(result is Result.Error)
        verifyNoInteractions(repository)
    }

    @Test
    fun `single character city name returns validation error`() = runTest {
        val result = getWeatherByCityUseCase("A")
        assertTrue(result is Result.Error)
        verifyNoInteractions(repository)
    }

    @Test
    fun `valid city name delegates to repository`() = runTest {
        whenever(repository.getWeatherByCity("Columbus")).thenReturn(Result.Success(fakeWeather))
        val result = getWeatherByCityUseCase("Columbus")
        assertTrue(result is Result.Success)
        verify(repository).getWeatherByCity("Columbus")
    }

    @Test
    fun `city name is trimmed before calling repository`() = runTest {
        whenever(repository.getWeatherByCity("Columbus")).thenReturn(Result.Success(fakeWeather))
        getWeatherByCityUseCase("  Columbus  ")
        verify(repository).getWeatherByCity("Columbus")
    }

    @Test
    fun `repository error is propagated`() = runTest {
        whenever(repository.getWeatherByCity("Atlantis"))
            .thenReturn(Result.Error("City not found"))
        val result = getWeatherByCityUseCase("Atlantis")
        assertTrue(result is Result.Error)
        assertEquals("City not found", (result as Result.Error).message)
    }

    @Test
    fun `saveLastSearchedCity delegates to repository`() = runTest {
        saveLastSearchedCityUseCase("Columbus")
        verify(repository).saveLastSearchedCity("Columbus")
    }
}
