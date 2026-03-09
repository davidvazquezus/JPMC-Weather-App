package com.weather.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.weather.app.presentation.navigation.WeatherNavGraph
import com.weather.app.presentation.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single Activity for the app. Hilt injects dependencies via @AndroidEntryPoint.
 * Compose content is set here; all navigation is handled by the NavGraph.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install splash screen before super.onCreate to avoid flicker
        installSplashScreen()
        super.onCreate(savedInstanceState)

        setContent {
            WeatherAppTheme {
                val navController = rememberNavController()
                WeatherNavGraph(navController = navController)
            }
        }
    }
}
