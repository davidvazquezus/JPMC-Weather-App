package com.weather.app.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a>\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0086\b\u00f8\u0001\u0000\u001a6\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\tH\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\n"}, d2 = {"onError", "Lcom/weather/app/util/Result;", "T", "block", "Lkotlin/Function2;", "", "", "", "onSuccess", "Lkotlin/Function1;", "app_debug"})
public final class ResultKt {
    
    /**
     * Convenience extension: run [block] only when result is Success.
     */
    @org.jetbrains.annotations.NotNull
    public static final <T extends java.lang.Object>com.weather.app.util.Result<T> onSuccess(@org.jetbrains.annotations.NotNull
    com.weather.app.util.Result<? extends T> $this$onSuccess, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super T, kotlin.Unit> block) {
        return null;
    }
    
    /**
     * Convenience extension: run [block] only when result is Error.
     */
    @org.jetbrains.annotations.NotNull
    public static final <T extends java.lang.Object>com.weather.app.util.Result<T> onError(@org.jetbrains.annotations.NotNull
    com.weather.app.util.Result<? extends T> $this$onError, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Throwable, kotlin.Unit> block) {
        return null;
    }
}