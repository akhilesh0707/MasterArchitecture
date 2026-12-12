package com.aqube.login.di

import com.aqube.data.factory.ServiceFactory
import com.aqube.login.data.service.LoginServiceApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

  @Provides
  @Singleton
  fun provideLoginServiceFactory(serviceFactory: ServiceFactory): LoginServiceApi =
    serviceFactory.create(LoginServiceApi::class.java)
}
