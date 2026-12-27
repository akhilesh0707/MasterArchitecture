package com.aqube.masterarchitecture.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.aqube.home.HomeScreen
import com.aqube.login.presentation.view.LoginScreen
import com.aqube.navigator.code.AppNavigator
import com.aqube.navigator.destinations.HomeDestination
import com.aqube.navigator.destinations.LoginDestination
import com.aqube.navigator.destinations.NavigationDestination
import com.aqube.navigator.destinations.SignUpDestination
import com.aqube.signup.SignUpScreen

private val composableDestination: Map<NavigationDestination, @Composable (AppNavigator, NavHostController) -> Unit> =
  mapOf(
    SignUpDestination() to { _, _ -> SignUpScreen() },
    HomeDestination to { _, navHostController -> HomeScreen(navController = navHostController) },
    LoginDestination() to { appNavigator, _ -> LoginScreen(appNavigator = appNavigator) }
  )

fun NavGraphBuilder.addComposableDestinations(appNavigator: AppNavigator, navHostController: NavHostController) {
  composableDestination.forEach { (destination, screenContent) ->
    composable(
      route = destination.route(),
      arguments = destination.arguments,
      deepLinks = destination.deepLink
    ) {
      screenContent(appNavigator, navHostController)
    }
  }
}
