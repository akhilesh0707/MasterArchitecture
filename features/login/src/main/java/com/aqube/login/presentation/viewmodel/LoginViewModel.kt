package com.aqube.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aqube.login.domain.model.User
import com.aqube.login.domain.usecase.LoginUseCase
import com.aqube.login.presentation.protocol.LoginInput
import com.aqube.login.presentation.protocol.LoginOutput
import com.aqube.login.presentation.protocol.LoginViewState
import com.aqube.login.presentation.validator.LoginValidator
import com.aqube.presentation.StateRenderer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase) : ViewModel() {

  private val _viewState = MutableStateFlow(LoginViewState())
  val viewState: StateFlow<LoginViewState> = _viewState.asStateFlow()

  private val _stateRendererFlow = MutableStateFlow<StateRenderer<LoginViewState, User>>(
    StateRenderer.ScreenContent(_viewState.value)
  )
  val stateRendererFlow: StateFlow<StateRenderer<LoginViewState, User>> = _stateRendererFlow.asStateFlow()

  private val _viewOutput = Channel<LoginOutput>(Channel.BUFFERED)
  val viewOutput = _viewOutput.receiveAsFlow()

  fun setInput(input: LoginInput) {
    when (input) {
      is LoginInput.LoginButtonClicked -> login()
      is LoginInput.PasswordUpdated -> updateState { copy(password = input.password) }
      is LoginInput.UserNameUpdated -> updateState { copy(username = input.username) }
      is LoginInput.RegisterButtonClicked -> setOutput { LoginOutput.NavigateToRegister }
    }
  }

  private fun updateState(transform: LoginViewState.() -> LoginViewState) {
    _viewState.update { current ->
      val updated = current.transform()
      val usernameError = LoginValidator.usernameError(updated.username)
      val passwordError = LoginValidator.passwordError(updated.password)
      val isLoginButtonEnabled = LoginValidator.canDoLogin(usernameError, passwordError)

      val newState = updated.copy(
        usernameError = usernameError,
        passwordError = passwordError,
        isLoginButtonEnabled = isLoginButtonEnabled
      )
      // Keep StateRenderer in sync with the latest form state
      _stateRendererFlow.value = StateRenderer.ScreenContent(newState)
      newState
    }
  }

  private fun setOutput(action: () -> LoginOutput) {
    viewModelScope.launch {
      _viewOutput.send(action())
    }
  }

  private fun login() {
    val currentState = _viewState.value
    if (!currentState.isLoginButtonEnabled) return

    viewModelScope.launch {
      // Pass currentState instead of the stale property
      _stateRendererFlow.value = StateRenderer.LoadingPopup(currentState)
      loginUseCase.execute(
        input = LoginUseCase.Input(username = currentState.username, password = currentState.password),
        success = { user -> _stateRendererFlow.value = StateRenderer.Success(user) },
        error = { error ->
          _stateRendererFlow.value = StateRenderer.ErrorPopup(currentState, error)
        }
      )
    }
  }
}
