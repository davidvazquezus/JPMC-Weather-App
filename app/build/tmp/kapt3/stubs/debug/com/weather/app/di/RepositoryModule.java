package com.weather.app.di;

import com.weather.app.BuildConfig;
import com.weather.app.data.api.WeatherApiService;
import com.weather.app.data.repository.WeatherRepositoryImpl;
import com.weather.app.domain.repository.WeatherRepository;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;

/**
 * Hilt module binding the [WeatherRepository] interface to its implementation.
 * Using @Binds is more efficient than @Provides for simple interface-to-class bindings.
 */
@dagger.Module
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'\u00a8\u0006\u0007"}, d2 = {"Lcom/weather/app/di/RepositoryModule;", "", "()V", "bindWeatherRepository", "Lcom/weather/app/domain/repository/WeatherRepository;", "impl", "Lcom/weather/app/data/repository/WeatherRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public abstract com.weather.app.domain.repository.WeatherRepository bindWeatherRepository(@org.jetbrains.annotations.NotNull
    com.weather.app.data.repository.WeatherRepositoryImpl impl);
}