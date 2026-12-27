package com.aqube.navigator.di

import com.aqube.navigator.code.AppNavigator
import com.aqube.navigator.code.AppNavigatorImp
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class NavigatorModule {
  abstract fun navigator(appNavigatorImp: AppNavigatorImp): AppNavigator

}
