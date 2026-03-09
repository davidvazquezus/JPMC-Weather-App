package com.weather.app.data.api;

import com.weather.app.data.model.GeocodingResponse;
import com.weather.app.data.model.WeatherResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Retrofit interface defining all OpenWeatherMap API endpoints used in this app.
 * Suspend functions allow calling within Kotlin Coroutines.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ9\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\u0012\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0014"}, d2 = {"Lcom/weather/app/data/api/WeatherApiService;", "", "getCityByCoordinates", "", "Lcom/weather/app/data/model/GeocodingResponse;", "lat", "", "lon", "limit", "", "apiKey", "", "(DDILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoordinatesByCity", "cityName", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWeatherByCoordinates", "Lcom/weather/app/data/model/WeatherResponse;", "units", "(DDLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface WeatherApiService {
    
    /**
     * Fetch current weather by geographic coordinates (preferred method per API docs).
     * @param lat Latitude
     * @param lon Longitude
     * @param apiKey OpenWeatherMap API key
     * @param units "imperial" = Fahrenheit, "metric" = Celsius, "standard" = Kelvin
     */
    @retrofit2.http.GET(value = "data/2.5/weather")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getWeatherByCoordinates(@retrofit2.http.Query(value = "lat")
    double lat, @retrofit2.http.Query(value = "lon")
    double lon, @retrofit2.http.Query(value = "appid")
    @org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @retrofit2.http.Query(value = "units")
    @org.jetbrains.annotations.NotNull
    java.lang.String units, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.data.model.WeatherResponse> $completion);
    
    /**
     * Geocoding API: convert city name to lat/lon coordinates.
     * Returns a list; first result is the best match.
     * @param cityName City name (optionally with state code and country code)
     * @param limit Max number of results (we only need 1)
     * @param apiKey OpenWeatherMap API key
     */
    @retrofit2.http.GET(value = "geo/1.0/direct")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCoordinatesByCity(@retrofit2.http.Query(value = "q")
    @org.jetbrains.annotations.NotNull
    java.lang.String cityName, @retrofit2.http.Query(value = "limit")
    int limit, @retrofit2.http.Query(value = "appid")
    @org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.weather.app.data.model.GeocodingResponse>> $completion);
    
    /**
     * Reverse geocoding: convert lat/lon back to a human-readable city name.
     * Used when displaying weather for the user's detected GPS location.
     */
    @retrofit2.http.GET(value = "geo/1.0/reverse")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCityByCoordinates(@retrofit2.http.Query(value = "lat")
    double lat, @retrofit2.http.Query(value = "lon")
    double lon, @retrofit2.http.Query(value = "limit")
    int limit, @retrofit2.http.Query(value = "appid")
    @org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.weather.app.data.model.GeocodingResponse>> $completion);
    
    /**
     * Retrofit interface defining all OpenWeatherMap API endpoints used in this app.
     * Suspend functions allow calling within Kotlin Coroutines.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}