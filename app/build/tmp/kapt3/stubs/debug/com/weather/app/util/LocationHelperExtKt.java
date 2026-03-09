package com.weather.app.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001ae\u0010\u0000\u001a\u00020\u0001*\u00020\u000226\u0010\u0003\u001a2\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00042!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f\u00a2\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u000b\u00a8\u0006\u000e"}, d2 = {"getCurrentLocation", "", "Lcom/weather/app/util/LocationHelper;", "onSuccess", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "lat", "lon", "onFailure", "Lkotlin/Function1;", "", "reason", "app_debug"})
public final class LocationHelperExtKt {
    
    /**
     * Kotlin extension function to call the Java [LocationHelper.getCurrentLocation]
     * with named lambda parameters, making call sites more readable.
     *
     * Example:
     *  locationHelper.getCurrentLocation(
     *      onSuccess = { lat, lon -> viewModel.fetchWeather(lat, lon) },
     *      onFailure = { reason -> log(reason) }
     *  )
     */
    public static final void getCurrentLocation(@org.jetbrains.annotations.NotNull
    com.weather.app.util.LocationHelper $this$getCurrentLocation, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function2<? super java.lang.Double, ? super java.lang.Double, kotlin.Unit> onSuccess, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onFailure) {
    }
}