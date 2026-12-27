package com.aqube.navigator.destinations

import androidx.navigation.NamedNavArgument

const val SIGNUP_ROUTE = "SignUpRoute"

class SignUpDestination : NavigationDestination {
  override fun route(): String =
    Screens.SignUpScreenRoute.route

  override val arguments: List<NamedNavArgument>
    get() = listOf() // you can pass any arguments
}
