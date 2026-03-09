package com.weather.app.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weather.app.domain.model.Weather
import com.weather.app.domain.usecase.GetLastSearchedCityUseCase
import com.weather.app.domain.usecase.GetWeatherByCityUseCase
import com.weather.app.domain.usecase.GetWeatherByLocationUseCase
import com.weather.app.domain.usecase.SaveLastSearchedCityUseCase
import com.weather.app.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the weather search and display screens.
 * Exposes a single [WeatherUiState] via [StateFlow] (unidirectional data flow).
 * Business logic is delegated to Use Cases, keeping the ViewModel lean.
 */
@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherByCity: GetWeatherByCityUseCase,
    private val getWeatherByLocation: GetWeatherByLocationUseCase,
    private val getLastSearchedCity: GetLastSearchedCityUseCase,
    private val saveLastSearchedCity: SaveLastSearchedCityUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        // Auto-load last searched city on app launch
        loadLastSearchedCity()
    }

    /**
     * Called on app launch to restore the last searched city from DataStore.
     */
    private fun loadLastSearchedCity() {
        viewModelScope.launch {
            val lastCity = getLastSearchedCity()
            if (!lastCity.isNullOrBlank()) {
                _uiState.update { it.copy(searchQuery = lastCity) }
                fetchWeatherForCity(lastCity)
            }
        }
    }

    /**
     * Updates the search input field in real-time as the user types.
     */
    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query, errorMessage = null) }
    }

    /**
     * Triggered when the user submits the search (taps search button or keyboard action).
     */
    fun onSearchSubmitted() {
        val city = _uiState.value.searchQuery.trim()
        if (city.isNotBlank()) {
            fetchWeatherForCity(city)
        }
    }

    /**
     * Fetches weather data for a named city.
     */
    fun fetchWeatherForCity(cityName: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            when (val result = getWeatherByCity(cityName)) {
                is Result.Success -> {
                    saveLastSearchedCity(cityName)
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            weather = result.data,
                            errorMessage = null
                        )
                    }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
                is Result.Loading -> { /* handled by isLoading flag */ }
            }
        }
    }

    /**
     * Fetches weather using the device's GPS coordinates.
     * Called after the user grants location permission.
     */
    fun fetchWeatherByLocation(lat: Double, lon: Double) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            when (val result = getWeatherByLocation(lat, lon)) {
                is Result.Success -> {
                    // Also save the returned city name so it persists
                    saveLastSearchedCity(result.data.cityName)
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            weather = result.data,
                            searchQuery = result.data.cityName,
                            errorMessage = null
                        )
                    }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
                is Result.Loading -> { /* handled by isLoading flag */ }
            }
        }
    }

    /** Clears any displayed error message. */
    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}

/**
 * Immutable UI state data class for the weather screen.
 * Using a single state object simplifies state management and avoids inconsistencies.
 */
data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather? = null,
    val searchQuery: String = "",
    val errorMessage: String? = null
)
