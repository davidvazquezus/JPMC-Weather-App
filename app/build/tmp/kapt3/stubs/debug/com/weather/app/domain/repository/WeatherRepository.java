package com.weather.app.domain.repository;

import com.weather.app.domain.model.Weather;
import com.weather.app.util.Result;

/**
 * Domain-layer repository interface.
 * The ViewModel depends on this abstraction, NOT on the concrete implementation.
 * This makes the ViewModel easily testable via mocking.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0011"}, d2 = {"Lcom/weather/app/domain/repository/WeatherRepository;", "", "getLastSearchedCity", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherByCity", "Lcom/weather/app/util/Result;", "Lcom/weather/app/domain/model/Weather;", "cityName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherByCoordinates", "lat", "", "lon", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLastSearchedCity", "", "app_debug"})
public abstract interface WeatherRepository {
    
    /**
     * Fetch weather for a given city name.
     * Internally geocodes the city name first, then fetches weather by coordinates.
     */
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getWeatherByCity(@org.jetbrains.annotations.NotNull
    java.lang.String cityName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion);
    
    /**
     * Fetch weather by geographic coordinates.
     * Used when the user grants location permission.
     */
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getWeatherByCoordinates(double lat, double lon, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion);
    
    /**
     * Retrieve the last searched city from persistent storage.
     * Returns null if no city has been searched yet.
     */
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getLastSearchedCity(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.String> $completion);
    
    /**
     * Persist the last searched city name for auto-loading on next launch.
     */
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object saveLastSearchedCity(@org.jetbrains.annotations.NotNull
    java.lang.String cityName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}