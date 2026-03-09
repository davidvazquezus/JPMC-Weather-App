package com.weather.app.domain.usecase;

import com.weather.app.domain.model.Weather;
import com.weather.app.domain.repository.WeatherRepository;
import com.weather.app.util.Result;
import javax.inject.Inject;

/**
 * Use case for fetching weather by GPS coordinates.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\f"}, d2 = {"Lcom/weather/app/domain/usecase/GetWeatherByLocationUseCase;", "", "repository", "Lcom/weather/app/domain/repository/WeatherRepository;", "(Lcom/weather/app/domain/repository/WeatherRepository;)V", "invoke", "Lcom/weather/app/util/Result;", "Lcom/weather/app/domain/model/Weather;", "lat", "", "lon", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GetWeatherByLocationUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.repository.WeatherRepository repository = null;
    
    @javax.inject.Inject
    public GetWeatherByLocationUseCase(@org.jetbrains.annotations.NotNull
    com.weather.app.domain.repository.WeatherRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(double lat, double lon, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion) {
        return null;
    }
}