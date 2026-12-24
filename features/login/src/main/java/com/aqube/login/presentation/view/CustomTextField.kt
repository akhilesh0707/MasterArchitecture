package com.aqube.login.presentation.view

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CustomTextField(
  state: TextFieldState,
  label: String,
  showError: Boolean,
  errorText: String,
  modifier: Modifier = Modifier,
  isPassword: Boolean = false,
  keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
  lineLimits: TextFieldLineLimits = TextFieldLineLimits.SingleLine,
  onKeyboardAction: KeyboardActionHandler? = null
) {
  val supportingTextContent: (@Composable () -> Unit)? = if (showError) {
    { Text(text = errorText, color = MaterialTheme.colorScheme.error) }
  } else {
    null
  }

  // Ensures default outline colors when showError is false
  val textFieldColors = OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    errorBorderColor = MaterialTheme.colorScheme.error
  )

  if (isPassword) {
    OutlinedSecureTextField(
      state = state,
      modifier = modifier.fillMaxWidth(),
      label = { Text(text = label) },
      textObfuscationMode = TextObfuscationMode.RevealLastTyped,
      keyboardOptions = keyboardOptions,
      onKeyboardAction = onKeyboardAction,
      isError = showError,
      supportingText = supportingTextContent,
      colors = textFieldColors
    )
  } else {
    OutlinedTextField(
      state = state,
      modifier = modifier.fillMaxWidth(),
      label = { Text(text = label) },
      lineLimits = lineLimits,
      keyboardOptions = keyboardOptions,
      onKeyboardAction = onKeyboardAction,
      isError = showError,
      supportingText = supportingTextContent,
      colors = textFieldColors
    )
  }
}
