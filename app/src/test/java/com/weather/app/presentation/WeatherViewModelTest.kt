package com.weather.app.presentation

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.weather.app.domain.model.Weather
import com.weather.app.domain.usecase.GetLastSearchedCityUseCase
import com.weather.app.domain.usecase.GetWeatherByCityUseCase
import com.weather.app.domain.usecase.GetWeatherByLocationUseCase
import com.weather.app.domain.usecase.SaveLastSearchedCityUseCase
import com.weather.app.presentation.weather.WeatherViewModel
import com.weather.app.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*
import org.junit.rules.TestRule
import org.mockito.kotlin.*

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    // Replaces Dispatchers.Main with a test dispatcher during tests
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    // Forces LiveData to execute synchronously (safe practice even with StateFlow)
    @get:Rule
    val instantTaskRule: TestRule = InstantTaskExecutorRule()

    // Mocked use cases - we test the ViewModel in isolation
    private val getWeatherByCity: GetWeatherByCityUseCase = mock()
    private val getWeatherByLocation: GetWeatherByLocationUseCase = mock()
    private val getLastSearchedCity: GetLastSearchedCityUseCase = mock()
    private val saveLastSearchedCity: SaveLastSearchedCityUseCase = mock()

    private lateinit var viewModel: WeatherViewModel

    private val fakeWeather = Weather(
        cityName = "Columbus",
        country = "US",
        temperatureF = 72.0,
        feelsLikeF = 70.0,
        tempMinF = 65.0,
        tempMaxF = 78.0,
        humidity = 55,
        pressure = 1013,
        windSpeed = 8.0,
        windDegrees = 180,
        description = "Clear sky",
        iconCode = "01d",
        visibility = 10000,
        cloudiness = 5,
        sunrise = 1700000000L,
        sunset = 1700040000L,
        timezone = -18000
    )

    @Before
    fun setUp() {
        // By default, no last city saved
        runTest { whenever(getLastSearchedCity()).thenReturn(null) }
        viewModel = WeatherViewModel(
            getWeatherByCity = getWeatherByCity,
            getWeatherByLocation = getWeatherByLocation,
            getLastSearchedCity = getLastSearchedCity,
            saveLastSearchedCity = saveLastSearchedCity
        )
    }

    @Test
    fun `initial state is empty with no loading`() = runTest {
        viewModel.uiState.test {
            val state = awaitItem()
            Assert.assertFalse(state.isLoading)
            Assert.assertNull(state.weather)
            Assert.assertNull(state.errorMessage)
            Assert.assertTrue(state.searchQuery.isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `fetchWeatherForCity success updates weather state`() = runTest {
        whenever(getWeatherByCity("Columbus")).thenReturn(Result.Success(fakeWeather))

        viewModel.uiState.test {
            awaitItem() // initial state

            viewModel.fetchWeatherForCity("Columbus")

            // Loading state
            val loadingState = awaitItem()
            Assert.assertTrue(loadingState.isLoading)

            // Success state
            val successState = awaitItem()
            Assert.assertFalse(successState.isLoading)
            Assert.assertEquals(fakeWeather, successState.weather)
            Assert.assertNull(successState.errorMessage)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `fetchWeatherForCity error updates errorMessage`() = runTest {
        val errorMsg = "City not found"
        whenever(getWeatherByCity("Atlantis")).thenReturn(Result.Error(errorMsg))

        viewModel.uiState.test {
            awaitItem() // initial state

            viewModel.fetchWeatherForCity("Atlantis")
            awaitItem() // loading

            val errorState = awaitItem()
            Assert.assertFalse(errorState.isLoading)
            Assert.assertNull(errorState.weather)
            Assert.assertEquals(errorMsg, errorState.errorMessage)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `fetchWeatherByLocation success updates weather and searchQuery`() = runTest {
        whenever(getWeatherByLocation(40.0, -83.0)).thenReturn(Result.Success(fakeWeather))

        viewModel.uiState.test {
            awaitItem()

            viewModel.fetchWeatherByLocation(40.0, -83.0)
            awaitItem() // loading

            val successState = awaitItem()
            Assert.assertEquals(fakeWeather, successState.weather)
            Assert.assertEquals("Columbus", successState.searchQuery)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `clearError removes errorMessage from state`() = runTest {
        whenever(getWeatherByCity("Atlantis")).thenReturn(Result.Error("Not found"))

        viewModel.fetchWeatherForCity("Atlantis")
        advanceUntilIdle()

        viewModel.clearError()
        advanceUntilIdle()

        Assert.assertNull(viewModel.uiState.value.errorMessage)
    }

    @Test
    fun `onSearchQueryChanged updates searchQuery in state`() = runTest {
        viewModel.onSearchQueryChanged("New York")
        Assert.assertEquals("New York", viewModel.uiState.value.searchQuery)
    }

    @Test
    fun `auto-load last city on init when city exists`() = runTest {
        // Reset and re-create VM with a saved city
        whenever(getLastSearchedCity()).thenReturn("Chicago")
        whenever(getWeatherByCity("Chicago")).thenReturn(Result.Success(fakeWeather))

        val vm = WeatherViewModel(
            getWeatherByCity = getWeatherByCity,
            getWeatherByLocation = getWeatherByLocation,
            getLastSearchedCity = getLastSearchedCity,
            saveLastSearchedCity = saveLastSearchedCity
        )

        advanceUntilIdle()

        verify(getWeatherByCity).invoke("Chicago")
        Assert.assertEquals(fakeWeather, vm.uiState.value.weather)
    }

    @Test
    fun `saveLastSearchedCity is called after successful fetch`() = runTest {
        whenever(getWeatherByCity("Columbus")).thenReturn(Result.Success(fakeWeather))

        viewModel.fetchWeatherForCity("Columbus")
        advanceUntilIdle()

        verify(saveLastSearchedCity).invoke("Columbus")
    }
}

/** Helper rule to replace Dispatchers.Main with a test dispatcher. */
@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    private val dispatcher: TestCoroutineDispatcher = TestCoroutineDispatcher()
) : org.junit.rules.TestWatcher() {
    override fun starting(description: org.junit.runner.Description) {
        Dispatchers.setMain(dispatcher)
    }
    override fun finished(description: org.junit.runner.Description) {
        Dispatchers.resetMain()
        dispatcher.cleanupTestCoroutines()
    }
}
