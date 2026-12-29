package cn.anling.inftool.lib.core

import kotlin.coroutines.cancellation.CancellationException

value class ThrowableError(val throwable: Throwable)
class ErrorException(
    val error: Any,
    cause: Throwable? = error as? Throwable,
) : Exception(cause?.message ?: error.toString(), cause)

inline fun <T> kotlin.Result<T>.toAnlingResult(): Result<T, ThrowableError> = this
    .map { it.success }
    .getOrElse { ThrowableError(it).failure }

inline fun <T, E : Any> kotlin.Result<T>.toAnlingResult(
    errorTransform: (Throwable) -> E,
): Result<T, E> = this
    .map { it.success }
    .getOrElse { errorTransform(it).failure }

inline fun <T, E : Any> Result<T, E>.toKotlinResult(
    throwableTransform: (E) -> Throwable = { ErrorException(it) },
): kotlin.Result<T> = when (this) {
    is Result.Success -> kotlin.Result.success(value)
    is Result.Failure -> kotlin.Result.failure(throwableTransform(error))
}

inline fun <T, E : Any> Result<T, E>.getOrThrow(): T = when (this) {
    is Result.Success -> value
    is Result.Failure -> throw ErrorException(error)
}

inline fun <T> errorCatching(block: () -> T): Result<T, ThrowableError> = try {
    block().success
} catch (e: CancellationException) {
    throw e
} catch (t: Throwable) {
    ThrowableError(t).failure
}

inline fun <T, E : Any> errorCatching(
    errorTransform: (Throwable) -> E,
    block: () -> T,
): Result<T, E> = try {
    block().success
} catch (e: CancellationException) {
    throw e
} catch (t: Throwable) {
    errorTransform(t).failure
}

inline fun <T : Any> T?.toOption(): Option<T> = when (this) {
    null -> none
    else -> this.some
}

inline fun <T : Any> Option<T>.getOrNull(): T? = when (this) {
    is Option.Some -> value
    Option.None -> null
}
