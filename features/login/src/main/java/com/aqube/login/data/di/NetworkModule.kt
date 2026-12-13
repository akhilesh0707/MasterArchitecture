package com.aqube.login.data.di

import com.aqube.data.connectivity.NetworkMonitorInterface
import com.aqube.data.constants.DISPATCHER_DEFAULT_TAG
import com.aqube.data.constants.USER_ID_TAG
import com.aqube.data.factory.ServiceFactory
import com.aqube.data.source.NetworkDataSource
import com.aqube.login.data.service.LoginServiceApi
import com.aqube.login.data.source.LoginRemote
import com.aqube.login.data.source.LoginRemoteImp
import com.aqube.login.domain.mapper.LoginMapper
import com.aqube.login.domain.mapper.LoginMapperImp
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineDispatcher

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

  @Provides
  @Singleton
  fun provideLoginServiceFactory(serviceFactory: ServiceFactory): LoginServiceApi =
    serviceFactory.create(LoginServiceApi::class.java)

  @Provides
  @Singleton
  fun provideNetworkDataSource(
    loginServiceApi: LoginServiceApi,
    gson: Gson,
    networkMonitorInterface: NetworkMonitorInterface,
    @Named(USER_ID_TAG) userIdProvider: () -> String
  ): NetworkDataSource<LoginServiceApi> =
    NetworkDataSource(loginServiceApi, gson, networkMonitorInterface, userIdProvider)

  @Provides
  @Singleton
  fun provideLoginMapper(@Named(DISPATCHER_DEFAULT_TAG) dispatcher: CoroutineDispatcher): LoginMapper =
    LoginMapperImp(dispatcher)

  @Provides
  @Singleton
  fun provideLoginRemoteImp(
    networkDataSource: NetworkDataSource<LoginServiceApi>,
    loginMapper: LoginMapper
  ): LoginRemote =
    LoginRemoteImp(networkDataSource, loginMapper)
}
