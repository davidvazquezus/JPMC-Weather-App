package com.weather.app.domain.usecase;

import com.weather.app.domain.repository.WeatherRepository;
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
public final class GetWeatherByLocationUseCase_Factory implements Factory<GetWeatherByLocationUseCase> {
  private final Provider<WeatherRepository> repositoryProvider;

  public GetWeatherByLocationUseCase_Factory(Provider<WeatherRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetWeatherByLocationUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetWeatherByLocationUseCase_Factory create(
      Provider<WeatherRepository> repositoryProvider) {
    return new GetWeatherByLocationUseCase_Factory(repositoryProvider);
  }

  public static GetWeatherByLocationUseCase newInstance(WeatherRepository repository) {
    return new GetWeatherByLocationUseCase(repository);
  }
}
