package com.weather.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class annotated with @HiltAndroidApp to trigger Hilt's code generation
 * and set up the dependency injection component hierarchy.
 */
@HiltAndroidApp
class WeatherApplication : Application()
