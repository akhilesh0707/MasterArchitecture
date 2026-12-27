package com.aqube.navigator.destinations

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

const val HOME_ROUTE = "HomeRoute"
const val USER_PARAM = "user"
const val USER_AGE = "age"
const val USER_FULL_NAME = "fullName"

class HomeDestination : NavigationDestination {

  fun createHome(user: String, fullName: String, age: Int) = "$HOME_ROUTE/$user/$fullName/$age"

  override fun destination(): String = Screens.HomeScreenRoute.route

  override val arguments: List<NamedNavArgument>
    get() = listOf(
      navArgument(USER_PARAM) { type = NavType.StringType },
      navArgument(USER_FULL_NAME) { type = NavType.StringType },
      navArgument(USER_AGE) { type = NavType.IntType }
    )
}

