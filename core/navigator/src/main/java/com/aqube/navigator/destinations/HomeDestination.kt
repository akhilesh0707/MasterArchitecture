package com.aqube.navigator.destinations

import android.net.Uri
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

const val USER_PARAM = "user"
const val USER_AGE = "age"
const val USER_FULL_NAME = "fullName"
const val HOME_ROUTE = "HomeRoute"

object HomeDestination : NavigationDestination {

  override fun route(): String =
    "$HOME_ROUTE/{$USER_PARAM}/{$USER_FULL_NAME}/{$USER_AGE}"

  override val arguments: List<NamedNavArgument> = listOf(
    navArgument(USER_PARAM) { type = NavType.StringType },
    navArgument(USER_FULL_NAME) { type = NavType.StringType },
    navArgument(USER_AGE) { type = NavType.IntType }
  )

  fun createRoute(user: String, fullName: String, age: Int): String =
    "$HOME_ROUTE/${Uri.encode(user)}/${Uri.encode(fullName)}/$age"
}
