package com.aqube.navigator.di

import com.aqube.navigator.code.AppNavigator
import com.aqube.navigator.code.AppNavigatorImp
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NavigatorModule {
  @Provides
  @Singleton
  fun provideNavigator(): AppNavigator =
    AppNavigatorImp()
}
