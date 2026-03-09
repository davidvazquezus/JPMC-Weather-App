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
public final class SaveLastSearchedCityUseCase_Factory implements Factory<SaveLastSearchedCityUseCase> {
  private final Provider<WeatherRepository> repositoryProvider;

  public SaveLastSearchedCityUseCase_Factory(Provider<WeatherRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveLastSearchedCityUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveLastSearchedCityUseCase_Factory create(
      Provider<WeatherRepository> repositoryProvider) {
    return new SaveLastSearchedCityUseCase_Factory(repositoryProvider);
  }

  public static SaveLastSearchedCityUseCase newInstance(WeatherRepository repository) {
    return new SaveLastSearchedCityUseCase(repository);
  }
}
