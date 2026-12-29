package cn.anling.inftool.lib.core

value object OptionIsNoneError

context(scope: ErrorScope<OptionIsNoneError>)
inline fun <T> Option<T>.orRaise(): T = when (this) {
    is Option.Some -> value
    Option.None -> raise(OptionIsNoneError)
}

context(scope: ErrorScope<E>)
inline fun <T, E : Any> Result<T, E>.orRaise(): T = when (this) {
    is Result.Success -> value
    is Result.Failure -> raise(error)
}

context(scope: ErrorScope<E>)
inline fun <T, E : Any, R : Any> Result<T, R>.orRaise(
    errorTransform: (R) -> E,
): T = when (this) {
    is Result.Success -> value
    is Result.Failure -> raise(errorTransform(error))
}

inline fun <T, E : Any> Result<T, E>.toOption(): Option<T> = when (this) {
    is Result.Success -> value.some
    is Result.Failure -> none
}

inline fun <T> Option<T>.toResult(): Result<T, OptionIsNoneError> = when (this) {
    is Option.Some -> value.success
    Option.None -> OptionIsNoneError.failure
}

inline fun <R, T : R, E : Any, O : R> Result<T, E>.getOrElse(block: (E) -> O): R = when (this) {
    is Result.Success -> value
    is Result.Failure -> block(error)
}

inline fun <R, T : R, O : R> Option<T>.getOrElse(block: () -> O): R = when (this) {
    is Option.Some -> value
    is Option.None -> block()
}

inline fun <T, E : Any, R> Result<T, E>.map(block: (T) -> R): Result<R, E> = when (this) {
    is Result.Success -> block(value).success
    is Result.Failure -> this
}

inline fun <T, R> Option<T>.map(block: (T) -> R): Option<R> = when (this) {
    is Option.Some -> block(value).some
    is Option.None -> this
}

inline fun <T, E : Any> Result<T, E>.onSuccess(block: (T) -> Unit): Result<T, E> = this.also {
    if (this is Result.Success) {
        block(value)
    }
}

inline fun <T, E : Any> Result<T, E>.onFailure(block: (E) -> Unit): Result<T, E> = this.also {
    if (this is Result.Failure) {
        block(error)
    }
}

inline val <T> T.some: Option.Some<T>
    get() = Option.Some(this)

inline val none: Option.None
    get() = Option.None

inline val <T> T.success: Result.Success<T>
    get() = Result.Success(this)

inline val <T : Any> T.failure: Result.Failure<T>
    get() = Result.Failure(this)
