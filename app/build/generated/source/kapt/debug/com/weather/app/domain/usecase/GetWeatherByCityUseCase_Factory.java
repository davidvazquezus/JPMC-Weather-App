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
public final class GetWeatherByCityUseCase_Factory implements Factory<GetWeatherByCityUseCase> {
  private final Provider<WeatherRepository> repositoryProvider;

  public GetWeatherByCityUseCase_Factory(Provider<WeatherRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetWeatherByCityUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetWeatherByCityUseCase_Factory create(
      Provider<WeatherRepository> repositoryProvider) {
    return new GetWeatherByCityUseCase_Factory(repositoryProvider);
  }

  public static GetWeatherByCityUseCase newInstance(WeatherRepository repository) {
    return new GetWeatherByCityUseCase(repository);
  }
}
