package com.aqube.domain.result

import com.aqube.domain.model.ErrorMessage
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive

// Executes the given onSuccess action if the OutCome is successful and the coroutine is active.
suspend inline fun <T> OutCome<T>.doOnSuccess(crossinline onSuccess: suspend (T) -> Unit): OutCome<T> {
  if (this is OutCome.Success<T> && currentCoroutineContext().isActive) {
    onSuccess(this.data)
  }
  return this
}

// Executes the given onEmpty action if the OutCome is empty and the coroutine is active.
suspend inline fun <T> OutCome<T>.doOnEmpty(crossinline onEmpty: suspend () -> Unit): OutCome<T> {
  if (this is OutCome.Empty<T> && currentCoroutineContext().isActive) {
    onEmpty()
  }
  return this
}

// Executes the given onError action with ErrorMessage if the OutCome is an Error and the coroutine is active.
suspend inline fun <T> OutCome<T>.doOnError(crossinline onError: suspend (ErrorMessage) -> Unit): OutCome<T> {
  if (this is OutCome.Error<T> && currentCoroutineContext().isActive) {
    onError(this.errorMessage())
  }
  return this
}

// Transforms the successful OutCome into another type using the provided mapper function.
suspend inline fun <T, R> OutCome<T>.map(crossinline mapper: suspend (T) -> R): OutCome<R> =
  when (this) {
    is OutCome.Success<T> -> OutCome.success(mapper(this.data))
    is OutCome.Error<T> -> OutCome.error(this.errorMessage())
    is OutCome.Empty<T> -> OutCome.empty()
  }

// Merges the current OutCome with another OutCome produced by a lazy function, using a merger function.
suspend inline fun <F, S, R> OutCome<F>.merge(
  crossinline lazy: suspend () -> OutCome<S>,
  crossinline merger: (F?, S?) -> R
): OutCome<R> {
  if (this is OutCome.Error<F>) {
    return OutCome.error(this.errorMessage())
  }

  val firstData = (this as? OutCome.Success<F>)?.data
  return when (val second = lazy()) {
    is OutCome.Success<S> -> OutCome.success(merger(firstData, second.data))

    is OutCome.Empty<S> -> {
      if (this is OutCome.Empty<F>) {
        OutCome.empty()
      } else {
        OutCome.success(merger(firstData, null))
      }
    }

    is OutCome.Error<S> -> OutCome.error(second.errorMessage())
  }
}
