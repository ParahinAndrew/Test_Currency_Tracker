package test.currency.tracker.core.common

suspend inline fun <T> safeCall(
    crossinline block: suspend () -> T
): Result<T> =
    runCatching { block() }
