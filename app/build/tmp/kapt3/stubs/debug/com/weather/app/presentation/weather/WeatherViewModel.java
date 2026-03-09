package com.weather.app.presentation.weather;

import androidx.lifecycle.ViewModel;
import com.weather.app.domain.model.Weather;
import com.weather.app.domain.usecase.GetLastSearchedCityUseCase;
import com.weather.app.domain.usecase.GetWeatherByCityUseCase;
import com.weather.app.domain.usecase.GetWeatherByLocationUseCase;
import com.weather.app.domain.usecase.SaveLastSearchedCityUseCase;
import com.weather.app.util.Result;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * ViewModel for the weather search and display screens.
 * Exposes a single [WeatherUiState] via [StateFlow] (unidirectional data flow).
 * Business logic is delegated to Use Cases, keeping the ViewModel lean.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0013H\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u0013R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001f"}, d2 = {"Lcom/weather/app/presentation/weather/WeatherViewModel;", "Landroidx/lifecycle/ViewModel;", "getWeatherByCity", "Lcom/weather/app/domain/usecase/GetWeatherByCityUseCase;", "getWeatherByLocation", "Lcom/weather/app/domain/usecase/GetWeatherByLocationUseCase;", "getLastSearchedCity", "Lcom/weather/app/domain/usecase/GetLastSearchedCityUseCase;", "saveLastSearchedCity", "Lcom/weather/app/domain/usecase/SaveLastSearchedCityUseCase;", "(Lcom/weather/app/domain/usecase/GetWeatherByCityUseCase;Lcom/weather/app/domain/usecase/GetWeatherByLocationUseCase;Lcom/weather/app/domain/usecase/GetLastSearchedCityUseCase;Lcom/weather/app/domain/usecase/SaveLastSearchedCityUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/weather/app/presentation/weather/WeatherUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "fetchWeatherByLocation", "lat", "", "lon", "fetchWeatherForCity", "cityName", "", "loadLastSearchedCity", "onSearchQueryChanged", "query", "onSearchSubmitted", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class WeatherViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.usecase.GetWeatherByCityUseCase getWeatherByCity = null;
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.usecase.GetWeatherByLocationUseCase getWeatherByLocation = null;
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.usecase.GetLastSearchedCityUseCase getLastSearchedCity = null;
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.usecase.SaveLastSearchedCityUseCase saveLastSearchedCity = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.weather.app.presentation.weather.WeatherUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.weather.app.presentation.weather.WeatherUiState> uiState = null;
    
    @javax.inject.Inject
    public WeatherViewModel(@org.jetbrains.annotations.NotNull
    com.weather.app.domain.usecase.GetWeatherByCityUseCase getWeatherByCity, @org.jetbrains.annotations.NotNull
    com.weather.app.domain.usecase.GetWeatherByLocationUseCase getWeatherByLocation, @org.jetbrains.annotations.NotNull
    com.weather.app.domain.usecase.GetLastSearchedCityUseCase getLastSearchedCity, @org.jetbrains.annotations.NotNull
    com.weather.app.domain.usecase.SaveLastSearchedCityUseCase saveLastSearchedCity) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.weather.app.presentation.weather.WeatherUiState> getUiState() {
        return null;
    }
    
    /**
     * Called on app launch to restore the last searched city from DataStore.
     */
    private final void loadLastSearchedCity() {
    }
    
    /**
     * Updates the search input field in real-time as the user types.
     */
    public final void onSearchQueryChanged(@org.jetbrains.annotations.NotNull
    java.lang.String query) {
    }
    
    /**
     * Triggered when the user submits the search (taps search button or keyboard action).
     */
    public final void onSearchSubmitted() {
    }
    
    /**
     * Fetches weather data for a named city.
     */
    public final void fetchWeatherForCity(@org.jetbrains.annotations.NotNull
    java.lang.String cityName) {
    }
    
    /**
     * Fetches weather using the device's GPS coordinates.
     * Called after the user grants location permission.
     */
    public final void fetchWeatherByLocation(double lat, double lon) {
    }
    
    /**
     * Clears any displayed error message.
     */
    public final void clearError() {
    }
}