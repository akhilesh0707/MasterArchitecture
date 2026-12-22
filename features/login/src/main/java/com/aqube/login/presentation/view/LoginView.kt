package com.aqube.login.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.aqube.login.presentation.viewmodel.LoginViewModel

@Composable
fun LoginScreen(loginViewModel: LoginViewModel) {
  val usernameState = rememberTextFieldState()
  val passwordState = rememberTextFieldState()
  val focusManager = LocalFocusManager.current
  val isFormValid = usernameState.text.isNotBlank() && passwordState.text.isNotBlank()

  Surface(modifier = Modifier.fillMaxSize()) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      OutlinedTextField(
        state = usernameState,
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 16.dp),
        label = { Text("Username") },
        lineLimits = TextFieldLineLimits.SingleLine,
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Email,
          imeAction = ImeAction.Next
        )
      )

      OutlinedSecureTextField(
        state = passwordState,
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 16.dp),
        label = { Text("Password") },
        textObfuscationMode = TextObfuscationMode.RevealLastTyped,
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Password,
          imeAction = ImeAction.Done
        ),
        onKeyboardAction = { performDefaultAction ->
          performDefaultAction()
          focusManager.clearFocus()
          if (isFormValid) {
            loginViewModel.login(usernameState.text.toString(), passwordState.text.toString())
          }
        }
      )

      Button(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 24.dp)
          .height(48.dp),
        enabled = isFormValid,
        onClick = {
          focusManager.clearFocus()
          loginViewModel.login(usernameState.text.toString(), passwordState.text.toString())
        }
      ) {
        Text("Login")
      }
    }
  }
}
