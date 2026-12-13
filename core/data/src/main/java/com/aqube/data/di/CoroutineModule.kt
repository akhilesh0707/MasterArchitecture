package com.aqube.data.di

import com.aqube.data.constants.DISPATCHER_DEFAULT_TAG
import com.aqube.data.constants.DISPATCHER_IO_TAG
import com.aqube.data.constants.DISPATCHER_MAIN_TAG
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

@Module
@InstallIn(SingletonComponent::class)
class CoroutineModule {

  @Provides
  @Singleton
  @Named(DISPATCHER_MAIN_TAG)
  fun provideCoroutineDispatcherMain(): CoroutineDispatcher =
    Dispatchers.Main

  @Provides
  @Singleton
  @Named(DISPATCHER_DEFAULT_TAG)
  fun provideCoroutineDispatcherDefault(): CoroutineDispatcher =
    Dispatchers.Default

  @Provides
  @Singleton
  @Named(DISPATCHER_IO_TAG)
  fun provideCoroutineDispatcherIO(): CoroutineDispatcher =
    Dispatchers.IO
}
