package com.aqube.navigator.destinations

sealed class Screens(val route: String) {
  data object LoginScreenRoute : Screens(route = LOGIN_ROUTE)
  data object SignUpScreenRoute : Screens(route = SIGNUP_ROUTE)
  data object HomeScreenRoute : Screens(route = "$HOME_ROUTE/${USER_PARAM}/${USER_FULL_NAME}/${USER_AGE}")
}
