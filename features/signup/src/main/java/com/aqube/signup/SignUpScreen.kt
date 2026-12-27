package com.aqube.signup

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.aqube.navigator.viewmodel.AppNavigatorViewModel

@Composable
@Preview
fun SignUpScreen() {
  var userName by remember { mutableStateOf("") }
  var password by remember { mutableStateOf("") }
  var confirmPassword by remember { mutableStateOf("") }
  var email by remember { mutableStateOf("") }

  val appNavigatorViewModel: AppNavigatorViewModel = hiltViewModel()

  Surface(modifier = Modifier.fillMaxSize()) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(
        modifier = Modifier.padding(all = 16.dp),
        text = stringResource(R.string.sign_up_title),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineLarge
      )
      OutlinedTextField(
        label = { Text(text = "UserName") },
        value = userName,
        onValueChange = { userName = it },
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 16.dp, top = 16.dp)
      )
      OutlinedTextField(
        label = { Text(text = "Email") },
        value = email,
        onValueChange = { email = it },
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 16.dp)
      )
      OutlinedTextField(
        label = { Text(text = "Password") },
        value = password,
        onValueChange = { password = it },
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 16.dp)
      )
      OutlinedTextField(
        label = { Text(text = "Confirm Password") },
        value = confirmPassword,
        onValueChange = { confirmPassword = it },
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 16.dp)
      )

      Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = { }
      ) {
        Text(text = "Sign Up")
      }
      TextButton(onClick = {
        appNavigatorViewModel.popBackStack()
      }) {
        Text(text = "If you have an account, Sign In Now!")
      }
    }
  }
}
