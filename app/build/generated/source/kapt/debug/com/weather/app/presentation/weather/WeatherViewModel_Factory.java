package com.weather.app.presentation.weather;

import com.weather.app.domain.usecase.GetLastSearchedCityUseCase;
import com.weather.app.domain.usecase.GetWeatherByCityUseCase;
import com.weather.app.domain.usecase.GetWeatherByLocationUseCase;
import com.weather.app.domain.usecase.SaveLastSearchedCityUseCase;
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
public final class WeatherViewModel_Factory implements Factory<WeatherViewModel> {
  private final Provider<GetWeatherByCityUseCase> getWeatherByCityProvider;

  private final Provider<GetWeatherByLocationUseCase> getWeatherByLocationProvider;

  private final Provider<GetLastSearchedCityUseCase> getLastSearchedCityProvider;

  private final Provider<SaveLastSearchedCityUseCase> saveLastSearchedCityProvider;

  public WeatherViewModel_Factory(Provider<GetWeatherByCityUseCase> getWeatherByCityProvider,
      Provider<GetWeatherByLocationUseCase> getWeatherByLocationProvider,
      Provider<GetLastSearchedCityUseCase> getLastSearchedCityProvider,
      Provider<SaveLastSearchedCityUseCase> saveLastSearchedCityProvider) {
    this.getWeatherByCityProvider = getWeatherByCityProvider;
    this.getWeatherByLocationProvider = getWeatherByLocationProvider;
    this.getLastSearchedCityProvider = getLastSearchedCityProvider;
    this.saveLastSearchedCityProvider = saveLastSearchedCityProvider;
  }

  @Override
  public WeatherViewModel get() {
    return newInstance(getWeatherByCityProvider.get(), getWeatherByLocationProvider.get(), getLastSearchedCityProvider.get(), saveLastSearchedCityProvider.get());
  }

  public static WeatherViewModel_Factory create(
      Provider<GetWeatherByCityUseCase> getWeatherByCityProvider,
      Provider<GetWeatherByLocationUseCase> getWeatherByLocationProvider,
      Provider<GetLastSearchedCityUseCase> getLastSearchedCityProvider,
      Provider<SaveLastSearchedCityUseCase> saveLastSearchedCityProvider) {
    return new WeatherViewModel_Factory(getWeatherByCityProvider, getWeatherByLocationProvider, getLastSearchedCityProvider, saveLastSearchedCityProvider);
  }

  public static WeatherViewModel newInstance(GetWeatherByCityUseCase getWeatherByCity,
      GetWeatherByLocationUseCase getWeatherByLocation,
      GetLastSearchedCityUseCase getLastSearchedCity,
      SaveLastSearchedCityUseCase saveLastSearchedCity) {
    return new WeatherViewModel(getWeatherByCity, getWeatherByLocation, getLastSearchedCity, saveLastSearchedCity);
  }
}
