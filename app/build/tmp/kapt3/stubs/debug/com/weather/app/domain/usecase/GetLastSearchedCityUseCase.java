package com.weather.app.domain.usecase;

import com.weather.app.domain.model.Weather;
import com.weather.app.domain.repository.WeatherRepository;
import com.weather.app.util.Result;
import javax.inject.Inject;

/**
 * Use case for retrieving the last searched city from persistent storage.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\b"}, d2 = {"Lcom/weather/app/domain/usecase/GetLastSearchedCityUseCase;", "", "repository", "Lcom/weather/app/domain/repository/WeatherRepository;", "(Lcom/weather/app/domain/repository/WeatherRepository;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GetLastSearchedCityUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.domain.repository.WeatherRepository repository = null;
    
    @javax.inject.Inject
    public GetLastSearchedCityUseCase(@org.jetbrains.annotations.NotNull
    com.weather.app.domain.repository.WeatherRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}