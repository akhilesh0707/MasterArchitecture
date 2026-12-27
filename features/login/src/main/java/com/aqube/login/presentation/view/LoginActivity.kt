package com.aqube.login.presentation.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import com.aqube.login.presentation.viewmodel.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : ComponentActivity() {
  private val viewModel: LoginViewModel by viewModels()
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      LoginScreen(
        loginViewModel = viewModel,
        onNavigateToMain = {
          // startActivity(Intent(this, MainActivity::class.java))
          // finish()
        },
        onNavigateToRegister = {
          // startActivity(Intent(this, RegisterActivity::class.java))
        }
      )
    }
  }
}
