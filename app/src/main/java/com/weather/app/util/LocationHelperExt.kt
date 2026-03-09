package com.weather.app.util

/**
 * Kotlin extension function to call the Java [LocationHelper.getCurrentLocation]
 * with named lambda parameters, making call sites more readable.
 *
 * Example:
 *   locationHelper.getCurrentLocation(
 *       onSuccess = { lat, lon -> viewModel.fetchWeather(lat, lon) },
 *       onFailure = { reason -> log(reason) }
 *   )
 */
fun LocationHelper.getCurrentLocation(
    onSuccess: (lat: Double, lon: Double) -> Unit,
    onFailure: (reason: String) -> Unit
) {
    getCurrentLocation(object : LocationHelper.LocationCallback {
        override fun onSuccess(lat: Double, lon: Double) = onSuccess(lat, lon)
        override fun onFailure(reason: String) = onFailure(reason)
    })
}
