package com.aqube.login.presentation.view

import com.aqube.login.R


sealed class LoginError : Error(){
  abstract fun getErrorMessage(): Int
  // No Entry - default state
  data object NoEntry: LoginError(){
    override fun getErrorMessage(): Int = R.string.no_error
  }
  // No Error
  data object NoError: LoginError(){
    override fun getErrorMessage(): Int = R.string.no_error
  }
  // Incorrect username
  data object InCorrectUserName: LoginError(){
    override fun getErrorMessage(): Int = R.string.incorrect_username
  }
  // Incorrect password
  data object InCorrectPassword: LoginError(){
    override fun getErrorMessage(): Int = R.string.incorrect_password
  }

  // Incorrect username length
  data object InCorrectUserNameLength: LoginError(){
    override fun getErrorMessage(): Int = R.string.incorrect_username_length
  }
  // Incorrect password length
  data object InCorrectPasswordLength: LoginError(){
    override fun getErrorMessage(): Int = R.string.incorrect_password_length
  }
}
