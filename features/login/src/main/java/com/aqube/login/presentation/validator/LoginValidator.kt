package com.aqube.login.presentation.validator

import com.aqube.login.presentation.error.LoginError

private const val USERNAME_LENGTH = 5
private const val PASSWORD_MIN_LENGTH = 6
private const val PASSWORD_MAX_LENGTH = 16

object LoginValidator {
  fun usernameError(username: String): LoginError =
    when {
      username.isEmpty() -> LoginError.NoEntry
      !isValidUserNameLength(username) -> LoginError.InCorrectUsernameLength
      !username.isAlphaNumeric() -> LoginError.InCorrectUsername
      else -> LoginError.NoError
    }

  fun passwordError(password: String): LoginError =
    when {
      password.isEmpty() -> LoginError.NoEntry
      !isValidPasswordLength(password) -> LoginError.InCorrectPasswordLength
      !password.isAlphaNumericWithSpecialCharacters() -> LoginError.InCorrectPassword
      else -> LoginError.NoError
    }

  private fun String.isAlphaNumericWithSpecialCharacters(): Boolean {
    val containsLowerCase = any { it.isLowerCase() }
    val containsUpperCase = any { it.isUpperCase() }
    val containsSpecialCharacters = any { !it.isLetterOrDigit() }
    val containsDigits = any { it.isDigit() }
    return containsDigits && containsLowerCase && containsUpperCase && containsSpecialCharacters
  }

  private fun isValidPasswordLength(password: String): Boolean =
    password.count() in PASSWORD_MIN_LENGTH..PASSWORD_MAX_LENGTH

  private fun isValidUserNameLength(userName: String): Boolean =
    userName.count() > USERNAME_LENGTH

  private fun String.isAlphaNumeric() =
    matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex())

  fun canDoLogin(usernameError: LoginError, passwordError: LoginError): Boolean =
    usernameError == LoginError.NoError && passwordError == LoginError.NoError
}
