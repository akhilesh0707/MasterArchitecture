package com.aqube.login.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aqube.login.presentation.error.LoginError
import com.aqube.login.presentation.protocol.LoginInput
import com.aqube.login.presentation.protocol.LoginOutput
import com.aqube.login.presentation.protocol.LoginViewState
import com.aqube.login.presentation.validator.LoginValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

  private var loginViewState = LoginViewState()

  //Output of viewmodel
  private val _viewOutput: Channel<LoginOutput> = Channel()
  val viewOutput = _viewOutput.receiveAsFlow()

  fun setInput(input: LoginInput) {
    when (input) {
      is LoginInput.LoginButtonClicked -> login()
      is LoginInput.PasswordUpdated -> {
        updateState { copy(password = input.password) }
      }

      is LoginInput.RegisterButtonClicked -> setOutput { LoginOutput.NavigateToRegister }
      is LoginInput.UserNameUpdated -> {
        updateState { copy(username = input.username) }
      }
    }
  }

  private fun updateState(updateState: LoginViewState.() -> LoginViewState) {
    loginViewState = loginViewState.updateState()
    validate()
  }

  private fun validate() {
    val usernameError: LoginError = LoginValidator.usernameError(loginViewState.username)
    val passwordError: LoginError = LoginValidator.passwordError(loginViewState.password)
    val isLoginButtonEnabled: Boolean = LoginValidator.canDoLogin(usernameError, passwordError)

    loginViewState = loginViewState.copy(
      isLoginButtonEnabled = isLoginButtonEnabled,
      usernameError = usernameError,
      passwordError = passwordError
    )
  }

  private fun setOutput(action: () -> LoginOutput) {
    viewModelScope.launch {
      _viewOutput.send(action())
    }
  }

  fun login() {

  }

}
