package com.weather.app.util

/**
 * Generic sealed class to represent the outcome of an operation.
 * Wraps either a successful value or a failure with an error message.
 *
 * Usage:
 *   when (result) {
 *       is Result.Success -> show(result.data)
 *       is Result.Error   -> showError(result.message)
 *       is Result.Loading -> showSpinner()
 *   }
 */
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String, val cause: Throwable? = null) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

/** Convenience extension: run [block] only when result is Success. */
inline fun <T> Result<T>.onSuccess(block: (T) -> Unit): Result<T> {
    if (this is Result.Success) block(data)
    return this
}

/** Convenience extension: run [block] only when result is Error. */
inline fun <T> Result<T>.onError(block: (String, Throwable?) -> Unit): Result<T> {
    if (this is Result.Error) block(message, cause)
    return this
}
