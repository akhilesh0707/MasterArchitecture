package com.aqube.login.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.aqube.login.R
import com.aqube.login.presentation.protocol.LoginInput
import com.aqube.login.presentation.protocol.LoginOutput
import com.aqube.login.presentation.protocol.LoginViewState
import com.aqube.login.presentation.viewmodel.LoginViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LoginScreen(loginViewState: LoginViewState, loginViewModel: LoginViewModel) {
  val focusManager = LocalFocusManager.current
  val usernameState = rememberTextFieldState(initialText = loginViewState.username)
  val passwordState = rememberTextFieldState(initialText = loginViewState.password)

  LaunchedEffect(usernameState) {
    snapshotFlow { usernameState.text.toString() }.collectLatest { text ->
      if (text != loginViewState.username) {
        loginViewModel.setInput(LoginInput.UserNameUpdated(text))
      }
    }
  }

  LaunchedEffect(passwordState) {
    snapshotFlow { passwordState.text.toString() }.collectLatest { text ->
      if (text != loginViewState.password) {
        loginViewModel.setInput(LoginInput.PasswordUpdated(text))
      }
    }
  }

  // React to viewOutput
  LaunchedEffect(loginViewModel) {
    loginViewModel.viewOutput.collect { output ->
      when (output) {
        is LoginOutput.NavigateToRegister -> {}
        is LoginOutput.NavigateToMain -> {}
        is LoginOutput.ShowError -> {}
      }
    }
  }

  Surface(modifier = Modifier.fillMaxSize()) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      // Username
      CustomTextField(
        state = usernameState,
        modifier = Modifier.padding(top = 16.dp),
        label = stringResource(id = R.string.username_label),
        showError = loginViewState.showUsernameError(),
        errorText = stringResource(id = loginViewState.usernameError.getErrorMessage()),
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Email,
          imeAction = ImeAction.Next
        )
      )

      // Password
      CustomTextField(
        state = passwordState,
        modifier = Modifier.padding(top = 16.dp),
        label = stringResource(id = R.string.password_label),
        isPassword = true,
        showError = loginViewState.showPasswordError(),
        errorText = stringResource(id = loginViewState.passwordError.getErrorMessage()),
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Password,
          imeAction = ImeAction.Done
        ),
        onKeyboardAction = { performDefaultAction ->
          performDefaultAction()
          focusManager.clearFocus()
          if (loginViewState.isLoginButtonEnabled) {
            loginViewModel.setInput(LoginInput.LoginButtonClicked)
          }
        }
      )

      Button(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 24.dp)
          .height(48.dp),
        enabled = loginViewState.isLoginButtonEnabled,
        onClick = {
          focusManager.clearFocus()
          loginViewModel.setInput(LoginInput.LoginButtonClicked)
        }
      ) {
        Text(text = stringResource(id = R.string.login_button_label))
      }

      TextButton(
        modifier = Modifier.padding(top = 8.dp),
        onClick = { loginViewModel.setInput(LoginInput.RegisterButtonClicked) }
      ) {
        Text(text = stringResource(id = R.string.register_button_label))
      }
    }
  }
}
