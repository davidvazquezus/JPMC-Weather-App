package com.weather.app.util;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class WeatherPreferences_Factory implements Factory<WeatherPreferences> {
  private final Provider<Context> contextProvider;

  public WeatherPreferences_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public WeatherPreferences get() {
    return newInstance(contextProvider.get());
  }

  public static WeatherPreferences_Factory create(Provider<Context> contextProvider) {
    return new WeatherPreferences_Factory(contextProvider);
  }

  public static WeatherPreferences newInstance(Context context) {
    return new WeatherPreferences(context);
  }
}
