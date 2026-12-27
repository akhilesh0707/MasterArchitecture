package com.aqube.navigator.destinations

import androidx.navigation.NamedNavArgument

const val LOGIN_ROUTE = "LoginRoute"

class LoginDestination : NavigationDestination {
  override fun destination(): String = Screens.LoginScreenRoute.route

  override val arguments: List<NamedNavArgument>
    get() = listOf() // you can pass any arguments
}
