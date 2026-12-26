package com.aqube.presentation

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import com.aqube.domain.model.ErrorMessage
import com.aqube.presentation.views.EmptyScreenView
import com.aqube.presentation.views.ErrorFullScreenView
import com.aqube.presentation.views.ErrorPopupView
import com.aqube.presentation.views.FullScreenLoadingView
import com.aqube.presentation.views.LoadingPopupView

/**
 * Class to handle State (success, error, loading)
 * S: for view state
 * O: Output
 */
sealed class StateRenderer<out S, O> {

  /** Content state */
  data class ScreenContent<S, O>(val viewState: S) : StateRenderer<S, O>()

  /**  Loading state */
  // 1 - Popup loading state
  data class LoadingPopup<S, O>(
    val viewState: S,
    @StringRes val loadingMessage: Int = R.string.loading
  ) : StateRenderer<S, O>()

  // 2 - Full screen loading state
  data class FullScreenLoading<S, O>(
    val viewState: S,
    @StringRes val loadingMessage: Int = R.string.loading
  ) :
    StateRenderer<S, O>()

  /** Error state */
  // 1 - Popup error state
  data class ErrorPopup<S, O>(
    val viewState: S,
    val errorMessage: ErrorMessage
  ) : StateRenderer<S, O>()

  // 2 - Full screen error state
  data class ErrorFullScreen<S, O>(
    val viewState: S,
    val errorMessage: ErrorMessage
  ) : StateRenderer<S, O>()

  /**  Empty state */
  data class Empty<S, O>(
    val viewState: S,
    @StringRes val emptyMessage: Int = R.string.no_data
  ) : StateRenderer<S, O>()

  /**  Success state */
  data class Success<S, O>(val output: O) : StateRenderer<S, O>()

  @Composable
  fun onUiState(action: @Composable (S) -> Unit): StateRenderer<S, O> {
    if (this is ScreenContent) {
      action(viewState)
    }
    return this
  }

  @Composable
  fun onLoading(action: @Composable (S) -> Unit): StateRenderer<S, O> {
    if (this is LoadingPopup) {
      action(viewState)
    } else if (this is FullScreenLoading) {
      action(viewState)
    }
    return this
  }

  fun onSuccess(action: (O) -> Unit): StateRenderer<S, O> {
    if (this is Success) {
      action(output)
    }
    return this
  }


  @Composable
  fun onErrorState(action: @Composable (S) -> Unit): StateRenderer<S, O> {
    if (this is ErrorPopup) {
      action(viewState)
    } else if (this is ErrorFullScreen) {
      action(viewState)
    }
    return this
  }

  fun onEmpty(action: () -> Unit): StateRenderer<S, O> {
    if (this is Empty) {
      action()
    }
    return this
  }

  companion object {
    @Composable
    fun <S, O> of(
      retryAction: () -> Unit = {},
      stateRenderer: StateRenderer<S, O>,
      block: @Composable StateRenderer<S, O>.() -> Unit
    ): StateRenderer<S, O> {
      //Show this before doing anything
      stateRenderer.block()

      when (stateRenderer) {
        is Empty -> EmptyScreenView(stateRenderer.emptyMessage)
        is ErrorFullScreen -> ErrorFullScreenView(stateRenderer.errorMessage, retryAction)
        is ErrorPopup -> ErrorPopupView(stateRenderer.errorMessage, retryAction)
        is FullScreenLoading -> FullScreenLoadingView(stateRenderer.loadingMessage)
        is LoadingPopup -> LoadingPopupView(stateRenderer.loadingMessage)
        else -> {}
      }
      return stateRenderer
    }
  }
}
