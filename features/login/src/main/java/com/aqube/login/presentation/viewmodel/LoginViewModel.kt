package com.aqube.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aqube.login.domain.usecase.LoginUseCase
import com.aqube.login.presentation.error.LoginError
import com.aqube.login.presentation.protocol.LoginInput
import com.aqube.login.presentation.protocol.LoginOutput
import com.aqube.login.presentation.protocol.LoginViewState
import com.aqube.login.presentation.validator.LoginValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase) : ViewModel() {

  private val _viewState = MutableStateFlow(LoginViewState())
  val viewState: StateFlow<LoginViewState> = _viewState.asStateFlow()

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
      val usernameError: LoginError = LoginValidator.usernameError(updated.username)
      val passwordError: LoginError = LoginValidator.passwordError(updated.password)
      val isLoginButtonEnabled: Boolean = LoginValidator.canDoLogin(usernameError, passwordError)

      updated.copy(
        usernameError = usernameError,
        passwordError = passwordError,
        isLoginButtonEnabled = isLoginButtonEnabled
      )
    }
  }

  private fun setOutput(action: () -> LoginOutput) {
    viewModelScope.launch {
      _viewOutput.send(action())
    }
  }

  private fun login() {
    if (!_viewState.value.isLoginButtonEnabled) return
    viewModelScope.launch {
      loginUseCase.execute(
        input = LoginUseCase.Input(
          username = viewState.value.username,
          password = viewState.value.password,
        ),
        success = {

        },
        empty = {},
        error = {},
      )
    }
  }
}
