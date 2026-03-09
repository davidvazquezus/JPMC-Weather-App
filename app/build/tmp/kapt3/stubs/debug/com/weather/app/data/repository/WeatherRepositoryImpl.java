package com.weather.app.data.repository;

import com.weather.app.BuildConfig;
import com.weather.app.data.api.WeatherApiService;
import com.weather.app.domain.model.Weather;
import com.weather.app.domain.repository.WeatherRepository;
import com.weather.app.util.Result;
import com.weather.app.util.WeatherPreferences;
import javax.inject.Inject;

/**
 * Concrete implementation of [WeatherRepository].
 * Responsible for coordinating between the network API and local DataStore.
 *
 * Injected via Hilt - the interface binding is declared in NetworkModule.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ\'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0019\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a"}, d2 = {"Lcom/weather/app/data/repository/WeatherRepositoryImpl;", "Lcom/weather/app/domain/repository/WeatherRepository;", "apiService", "Lcom/weather/app/data/api/WeatherApiService;", "preferences", "Lcom/weather/app/util/WeatherPreferences;", "(Lcom/weather/app/data/api/WeatherApiService;Lcom/weather/app/util/WeatherPreferences;)V", "apiKey", "", "getLastSearchedCity", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherByCity", "Lcom/weather/app/util/Result;", "Lcom/weather/app/domain/model/Weather;", "cityName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherByCoordinates", "lat", "", "lon", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseHttpError", "code", "", "saveLastSearchedCity", "", "app_debug"})
public final class WeatherRepositoryImpl implements com.weather.app.domain.repository.WeatherRepository {
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.data.api.WeatherApiService apiService = null;
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.util.WeatherPreferences preferences = null;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String apiKey = "7f1df90e255cbd9a889511d1435adaac";
    
    @javax.inject.Inject
    public WeatherRepositoryImpl(@org.jetbrains.annotations.NotNull
    com.weather.app.data.api.WeatherApiService apiService, @org.jetbrains.annotations.NotNull
    com.weather.app.util.WeatherPreferences preferences) {
        super();
    }
    
    /**
     * Geocodes the city name to coordinates first, then fetches weather.
     * Returns [Result.Error] with a user-friendly message on any failure.
     */
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getWeatherByCity(@org.jetbrains.annotations.NotNull
    java.lang.String cityName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getWeatherByCoordinates(double lat, double lon, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object getLastSearchedCity(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.Nullable
    public java.lang.Object saveLastSearchedCity(@org.jetbrains.annotations.NotNull
    java.lang.String cityName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Translates HTTP status codes into user-friendly error messages.
     */
    private final java.lang.String parseHttpError(int code) {
        return null;
    }
}