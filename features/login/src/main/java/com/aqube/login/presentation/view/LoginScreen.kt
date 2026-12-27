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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aqube.domain.model.toJson
import com.aqube.login.R
import com.aqube.login.presentation.protocol.LoginInput
import com.aqube.login.presentation.protocol.LoginOutput
import com.aqube.login.presentation.protocol.LoginViewState
import com.aqube.login.presentation.viewmodel.LoginViewModel
import com.aqube.navigator.code.AppNavigator
import com.aqube.navigator.destinations.HomeDestination
import com.aqube.navigator.destinations.Screens
import com.aqube.presentation.StateRenderer
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LoginScreen(appNavigator: AppNavigator) {
  val loginViewModel: LoginViewModel = hiltViewModel()
  val stateRenderer by loginViewModel.stateRendererFlow.collectAsStateWithLifecycle()

  // React to one-off navigation outputs
  LaunchedEffect(loginViewModel) {
    loginViewModel.viewOutput.collect { output ->
      when (output) {
        is LoginOutput.NavigateToSignUp -> appNavigator.navigate(destination = Screens.SignUpScreenRoute.route)

        is LoginOutput.NavigateToMain -> {
          appNavigator.navigate(
            destination = HomeDestination.createRoute(user = output.user.toJson(), output.user.fullName, age = 41)
          )
        }
      }
    }
  }

  StateRenderer.of(
    retryAction = { loginViewModel.setInput(LoginInput.LoginButtonClicked) },
    stateRenderer = stateRenderer
  ) {
    onUiState { viewState ->
      LoginContent(viewState = viewState, loginViewModel = loginViewModel)
    }
    onLoadingState { viewState ->
      LoginContent(viewState = viewState, loginViewModel = loginViewModel)
    }
    onErrorState { viewState ->
      // Uncomment this so the form stays visible behind ErrorPopupView
      LoginContent(viewState = viewState, loginViewModel = loginViewModel)
    }
    onSuccessState { user ->
      // Render the form in the background while transitioning so there is no white flash
      LoginContent(viewState = loginViewModel.viewState.collectAsState().value, loginViewModel = loginViewModel)
      // Trigger actual navigation to MainActivity
      LaunchedEffect(user) {
        appNavigator.navigate(destination = HomeDestination.createRoute(user = user.toJson(), user.fullName, age = 41))
      }
    }
  }
}

@Composable
private fun LoginContent(viewState: LoginViewState, loginViewModel: LoginViewModel) {
  val focusManager = LocalFocusManager.current
  val usernameState = rememberTextFieldState(initialText = viewState.username)
  val passwordState = rememberTextFieldState(initialText = viewState.password)

  LaunchedEffect(usernameState) {
    snapshotFlow { usernameState.text.toString() }.collectLatest { text ->
      if (text != viewState.username) {
        loginViewModel.setInput(LoginInput.UserNameUpdated(text))
      }
    }
  }

  LaunchedEffect(passwordState) {
    snapshotFlow { passwordState.text.toString() }.collectLatest { text ->
      if (text != viewState.password) {
        loginViewModel.setInput(LoginInput.PasswordUpdated(text))
      }
    }
  }

  Surface(modifier = Modifier.fillMaxSize()) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      Text(
        modifier = Modifier.padding(all = 16.dp),
        text = stringResource(R.string.sign_in_title),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineLarge
      )

      CustomTextField(
        state = usernameState,
        modifier = Modifier.padding(top = 16.dp),
        label = stringResource(id = R.string.username_label),
        showError = viewState.showUsernameError(),
        errorText = stringResource(id = viewState.usernameError.getErrorMessage()),
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Email,
          imeAction = ImeAction.Next
        )
      )

      CustomTextField(
        state = passwordState,
        modifier = Modifier.padding(top = 16.dp),
        label = stringResource(id = R.string.password_label),
        isPassword = true,
        showError = viewState.showPasswordError(),
        errorText = stringResource(id = viewState.passwordError.getErrorMessage()),
        keyboardOptions = KeyboardOptions(
          keyboardType = KeyboardType.Password,
          imeAction = ImeAction.Done
        ),
        onKeyboardAction = { performDefaultAction ->
          performDefaultAction()
          focusManager.clearFocus()
          if (viewState.isLoginButtonEnabled) {
            loginViewModel.setInput(LoginInput.LoginButtonClicked)
          }
        }
      )

      Button(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 24.dp)
          .height(48.dp),
        enabled = viewState.isLoginButtonEnabled,
        onClick = {
          focusManager.clearFocus()
          loginViewModel.setInput(LoginInput.LoginButtonClicked)
        }
      ) {
        Text(text = stringResource(id = R.string.login_button_label))
      }

      TextButton(
        modifier = Modifier.padding(top = 8.dp),
        onClick = { loginViewModel.setInput(LoginInput.SignUpButtonClicked) }
      ) {
        Text(text = stringResource(id = R.string.sign_up_button_label))
      }
    }
  }
}
