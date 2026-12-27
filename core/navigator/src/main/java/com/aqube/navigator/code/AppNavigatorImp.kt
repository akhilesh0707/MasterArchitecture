package com.aqube.navigator.code

import androidx.navigation.NavOptionsBuilder
import com.aqube.navigator.event.NavigatorEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Singleton

@Singleton
class AppNavigatorImp() : AppNavigator {
  private val navigationEvent = Channel<NavigatorEvent>()

  override fun navigateUp(): Boolean = navigationEvent.trySend(NavigatorEvent.NavigateUp).isSuccess

  override fun popBackStack() {
    navigationEvent.trySend(NavigatorEvent.PopBackStack)
  }

  override fun navigate(
    destination: String,
    builder: NavOptionsBuilder.() -> Unit
  ): Boolean =
    navigationEvent.trySend(NavigatorEvent.Directions(destination, builder)).isSuccess


  override val destinations: Flow<NavigatorEvent>
    get() = navigationEvent.receiveAsFlow()
}
