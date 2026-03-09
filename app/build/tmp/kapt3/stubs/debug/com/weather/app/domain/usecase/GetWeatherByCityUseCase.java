package com.weather.app.domain.usecase;

import com.weather.app.domain.model.Weather;
import com.weather.app.domain.repository.WeatherRepository;
import com.weather.app.util.Result;
import javax.inject.Inject;

/**
 * Use case for searching weather by city name.
 * Encapsulates the business rule: trim and validate input before calling the repository.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b"}, d2 = {"Lcom/weather/app/domain/usecase/GetWeatherByCityUseCase;", "", "repository", "Lcom/weather/app/domain/repository/WeatherRepository;", "(Lcom/weather/app/domain/repository/WeatherRepository;)V", "invoke", "Lcom/weather/app/util/Result;", "Lcom/weather/app/domain/model/Weather;", "cityName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GetWeatherByCityUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.repository.WeatherRepository repository = null;
    
    @javax.inject.Inject
    public GetWeatherByCityUseCase(@org.jetbrains.annotations.NotNull
    com.weather.app.domain.repository.WeatherRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull
    java.lang.String cityName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.weather.app.util.Result<com.weather.app.domain.model.Weather>> $completion) {
        return null;
    }
}