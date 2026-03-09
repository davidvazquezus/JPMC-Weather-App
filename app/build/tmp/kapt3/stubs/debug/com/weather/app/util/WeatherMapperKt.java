package com.weather.app.util;

import com.weather.app.data.model.WeatherResponse;
import com.weather.app.domain.model.Weather;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"toDomainModel", "Lcom/weather/app/domain/model/Weather;", "Lcom/weather/app/data/model/WeatherResponse;", "app_debug"})
public final class WeatherMapperKt {
    
    /**
     * Extension function to map the raw API [WeatherResponse] to our clean [Weather] domain model.
     * Centralizing this mapping logic avoids duplication and makes API changes easy to handle.
     */
    @org.jetbrains.annotations.NotNull
    public static final com.weather.app.domain.model.Weather toDomainModel(@org.jetbrains.annotations.NotNull
    com.weather.app.data.model.WeatherResponse $this$toDomainModel) {
        return null;
    }
}