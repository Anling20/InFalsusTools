package cn.anling.inftool.lib.core

sealed interface Option<out T> {
    value class Some<T>(val value: T) : Option<T>
    value object None : Option<Nothing>
}

sealed interface Result<out T, out E : Any> {
    value class Success<T>(val value: T) : Result<T, Nothing>
    value class Failure<E : Any>(val error: E) : Result<Nothing, E>
}
