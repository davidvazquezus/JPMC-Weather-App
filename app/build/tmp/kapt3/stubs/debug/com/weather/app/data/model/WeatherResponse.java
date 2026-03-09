package com.weather.app.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Root response from OpenWeatherMap /data/2.5/weather endpoint.
 * Field names match the API JSON keys via @SerializedName.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\n\u00a2\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0015H\u00c6\u0003J\t\u00100\u001a\u00020\nH\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\bH\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010(J\t\u00104\u001a\u00020\fH\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\t\u00106\u001a\u00020\u0010H\u00c6\u0003J\t\u00107\u001a\u00020\u0012H\u00c6\u0003J\t\u00108\u001a\u00020\nH\u00c6\u0003J\u0086\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u00c6\u0001\u00a2\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020\nH\u00d6\u0001J\t\u0010?\u001a\u00020\u0015H\u00d6\u0001R\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b\'\u0010(R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-\u00a8\u0006@"}, d2 = {"Lcom/weather/app/data/model/WeatherResponse;", "", "coord", "Lcom/weather/app/data/model/Coord;", "weather", "", "Lcom/weather/app/data/model/WeatherDescription;", "main", "Lcom/weather/app/data/model/MainWeather;", "visibility", "", "wind", "Lcom/weather/app/data/model/Wind;", "clouds", "Lcom/weather/app/data/model/Clouds;", "timestamp", "", "sys", "Lcom/weather/app/data/model/Sys;", "timezone", "cityName", "", "statusCode", "(Lcom/weather/app/data/model/Coord;Ljava/util/List;Lcom/weather/app/data/model/MainWeather;Ljava/lang/Integer;Lcom/weather/app/data/model/Wind;Lcom/weather/app/data/model/Clouds;JLcom/weather/app/data/model/Sys;ILjava/lang/String;I)V", "getCityName", "()Ljava/lang/String;", "getClouds", "()Lcom/weather/app/data/model/Clouds;", "getCoord", "()Lcom/weather/app/data/model/Coord;", "getMain", "()Lcom/weather/app/data/model/MainWeather;", "getStatusCode", "()I", "getSys", "()Lcom/weather/app/data/model/Sys;", "getTimestamp", "()J", "getTimezone", "getVisibility", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWeather", "()Ljava/util/List;", "getWind", "()Lcom/weather/app/data/model/Wind;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/weather/app/data/model/Coord;Ljava/util/List;Lcom/weather/app/data/model/MainWeather;Ljava/lang/Integer;Lcom/weather/app/data/model/Wind;Lcom/weather/app/data/model/Clouds;JLcom/weather/app/data/model/Sys;ILjava/lang/String;I)Lcom/weather/app/data/model/WeatherResponse;", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class WeatherResponse {
    @com.google.gson.annotations.SerializedName(value = "coord")
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.data.model.Coord coord = null;
    @com.google.gson.annotations.SerializedName(value = "weather")
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.weather.app.data.model.WeatherDescription> weather = null;
    @com.google.gson.annotations.SerializedName(value = "main")
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.data.model.MainWeather main = null;
    @com.google.gson.annotations.SerializedName(value = "visibility")
    @org.jetbrains.annotations.Nullable
    private final java.lang.Integer visibility = null;
    @com.google.gson.annotations.SerializedName(value = "wind")
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.data.model.Wind wind = null;
    @com.google.gson.annotations.SerializedName(value = "clouds")
    @org.jetbrains.annotations.Nullable
    private final com.weather.app.data.model.Clouds clouds = null;
    @com.google.gson.annotations.SerializedName(value = "dt")
    private final long timestamp = 0L;
    @com.google.gson.annotations.SerializedName(value = "sys")
    @org.jetbrains.annotations.NotNull
    private final com.weather.app.data.model.Sys sys = null;
    @com.google.gson.annotations.SerializedName(value = "timezone")
    private final int timezone = 0;
    @com.google.gson.annotations.SerializedName(value = "name")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String cityName = null;
    @com.google.gson.annotations.SerializedName(value = "cod")
    private final int statusCode = 0;
    
    public WeatherResponse(@org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Coord coord, @org.jetbrains.annotations.NotNull
    java.util.List<com.weather.app.data.model.WeatherDescription> weather, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.MainWeather main, @org.jetbrains.annotations.Nullable
    java.lang.Integer visibility, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Wind wind, @org.jetbrains.annotations.Nullable
    com.weather.app.data.model.Clouds clouds, long timestamp, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Sys sys, int timezone, @org.jetbrains.annotations.NotNull
    java.lang.String cityName, int statusCode) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Coord getCoord() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.weather.app.data.model.WeatherDescription> getWeather() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.MainWeather getMain() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Integer getVisibility() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Wind getWind() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.weather.app.data.model.Clouds getClouds() {
        return null;
    }
    
    public final long getTimestamp() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Sys getSys() {
        return null;
    }
    
    public final int getTimezone() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCityName() {
        return null;
    }
    
    public final int getStatusCode() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Coord component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component10() {
        return null;
    }
    
    public final int component11() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.weather.app.data.model.WeatherDescription> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.MainWeather component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Integer component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Wind component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.weather.app.data.model.Clouds component6() {
        return null;
    }
    
    public final long component7() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.Sys component8() {
        return null;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.weather.app.data.model.WeatherResponse copy(@org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Coord coord, @org.jetbrains.annotations.NotNull
    java.util.List<com.weather.app.data.model.WeatherDescription> weather, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.MainWeather main, @org.jetbrains.annotations.Nullable
    java.lang.Integer visibility, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Wind wind, @org.jetbrains.annotations.Nullable
    com.weather.app.data.model.Clouds clouds, long timestamp, @org.jetbrains.annotations.NotNull
    com.weather.app.data.model.Sys sys, int timezone, @org.jetbrains.annotations.NotNull
    java.lang.String cityName, int statusCode) {
        return null;
    }
    
    @java.lang.Override
    public boolean equals(@org.jetbrains.annotations.Nullable
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return null;
    }
}