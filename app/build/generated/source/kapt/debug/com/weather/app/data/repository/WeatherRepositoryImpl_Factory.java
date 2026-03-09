package com.weather.app.data.repository;

import com.weather.app.data.api.WeatherApiService;
import com.weather.app.util.WeatherPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class WeatherRepositoryImpl_Factory implements Factory<WeatherRepositoryImpl> {
  private final Provider<WeatherApiService> apiServiceProvider;

  private final Provider<WeatherPreferences> preferencesProvider;

  public WeatherRepositoryImpl_Factory(Provider<WeatherApiService> apiServiceProvider,
      Provider<WeatherPreferences> preferencesProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.preferencesProvider = preferencesProvider;
  }

  @Override
  public WeatherRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), preferencesProvider.get());
  }

  public static WeatherRepositoryImpl_Factory create(Provider<WeatherApiService> apiServiceProvider,
      Provider<WeatherPreferences> preferencesProvider) {
    return new WeatherRepositoryImpl_Factory(apiServiceProvider, preferencesProvider);
  }

  public static WeatherRepositoryImpl newInstance(WeatherApiService apiService,
      WeatherPreferences preferences) {
    return new WeatherRepositoryImpl(apiService, preferences);
  }
}
