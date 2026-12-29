package cn.anling.inftool.lib.core

@DslMarker
annotation class ErrorScopeMarker

@ErrorScopeMarker
class ErrorScope<E : Any> internal constructor() {
    internal lateinit var error: E
        private set
    internal val raiseSignal by lazy { RaiseSignal() }

    fun raise(error: E): Nothing {
        this.error = error
        throw raiseSignal
    }
}

internal expect class RaiseSignal() : Exception

context(scope: ErrorScope<E>)
inline fun <E : Any> raise(error: E): Nothing = scope.raise(error)

fun <T, E : Any> errorScope(
    block: context(ErrorScope<E>) () -> T,
): Result<T, E> {
    val scope = ErrorScope<E>()
    return try {
        block(scope).success
    } catch (e: RaiseSignal) {
        when (e === scope.raiseSignal) {
            true -> scope.error.failure
            else -> throw e
        }
    }
}

suspend fun <T, E : Any> errorScopeSuspend(
    block: suspend context(ErrorScope<E>) () -> T,
): Result<T, E> {
    val scope = ErrorScope<E>()
    return try {
        block(scope).success
    } catch (e: RaiseSignal) {
        when (e === scope.raiseSignal) {
            true -> scope.error.failure
            else -> throw e
        }
    }
}
