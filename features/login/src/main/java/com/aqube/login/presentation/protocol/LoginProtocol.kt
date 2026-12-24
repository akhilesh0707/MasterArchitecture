package com.aqube.login.presentation.protocol

import com.aqube.domain.model.ErrorMessage
import com.aqube.login.presentation.error.LoginError

sealed class LoginInput {
  data class UserNameUpdated(val username: String) : LoginInput()
  data class PasswordUpdated(val password: String) : LoginInput()
  object LoginButtonClicked : LoginInput()
  object RegisterButtonClicked : LoginInput()
}

sealed class LoginOutput {
  object NavigateToMain : LoginOutput()
  object NavigateToRegister : LoginOutput()
  data class ShowError(val errorMessage: ErrorMessage) : LoginOutput()
}

data class LoginViewState(
  val username: String = "",
  val password: String = "",
  val isLoginButtonEnabled: Boolean = false,
  val usernameError: LoginError = LoginError.NoEntry,
  val passwordError: LoginError = LoginError.NoEntry
) {
  fun showUsernameError() =
    usernameError != LoginError.NoError && usernameError != LoginError.NoEntry
  fun showPasswordError() =
    passwordError != LoginError.NoError && passwordError != LoginError.NoEntry
}
