package com.aqube.navigator.code

import androidx.navigation.NavOptionsBuilder
import com.aqube.navigator.event.NavigatorEvent
import kotlinx.coroutines.flow.Flow

interface AppNavigator {
  fun navigateUp(): Boolean
  fun popBackStack()
  fun navigate(destination: String, builder: NavOptionsBuilder.() -> Unit = { launchSingleTop = true }): Boolean
  val destinations: Flow<NavigatorEvent>

}
