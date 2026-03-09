package com.weather.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.weather.app.presentation.weather.WeatherScreen

/** Navigation route constants to avoid magic strings throughout the app. */
object Routes {
    const val WEATHER = "weather"
}

/**
 * Root navigation graph for the app.
 * Currently a single screen; structure allows easy addition of future screens
 * (e.g., forecast, settings) without refactoring.
 */
@Composable
fun WeatherNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.WEATHER
    ) {
        composable(Routes.WEATHER) {
            WeatherScreen()
        }
    }
}
