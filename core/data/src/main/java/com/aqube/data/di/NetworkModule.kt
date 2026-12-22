package com.aqube.data.di

import android.content.Context
import com.aqube.data.BuildConfig
import com.aqube.data.OkHttpClientProvider
import com.aqube.data.connectivity.NetworkMonitorImp
import com.aqube.data.connectivity.NetworkMonitorInterface
import com.aqube.data.constants.CHUCKER_INTERCEPTOR_TAG
import com.aqube.data.constants.CONNECTIVITY_INTERCEPTOR_TAG
import com.aqube.data.constants.HEADER_INTERCEPTOR_TAG
import com.aqube.data.constants.OKHTTP_LOGGING_INTERCEPTOR_TAG
import com.aqube.data.constants.OKHTTP_TIMEOUT_SECONDS_TAG
import com.aqube.data.factory.ServiceFactory
import com.aqube.data.interceptors.SessionAuthenticator
import com.aqube.data.okhttp.OkHttpClientProviderInterface
import com.aqube.data.service.SessionService
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton
import okhttp3.Call
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

  @Provides
  @Singleton
  fun provideGson(): Gson =
    GsonBuilder().create()

  @Provides
  @Singleton
  fun provideGsonConverterFactory(gson: Gson): GsonConverterFactory =
    GsonConverterFactory.create(gson)

  @Provides
  @Singleton
  fun provideNetworkMonitor(context: Context): NetworkMonitorInterface =
    NetworkMonitorImp(context)

  @Provides
  @Singleton
  fun provideOkHttpClientProvider(): OkHttpClientProviderInterface =
    OkHttpClientProvider()

  @Provides
  @Singleton
  fun provideOkHttpClient(
    @Named(CONNECTIVITY_INTERCEPTOR_TAG) connectivityInterceptor: Interceptor,
    @Named(OKHTTP_LOGGING_INTERCEPTOR_TAG) okHttpLoggingInterceptor: Interceptor,
    @Named(HEADER_INTERCEPTOR_TAG) headerInterceptor: Interceptor,
    sessionAuthenticator: SessionAuthenticator,
    @Named(CHUCKER_INTERCEPTOR_TAG) chuckerInterceptor: Interceptor,
    okHttpClientProvider: OkHttpClientProviderInterface
  ): OkHttpClient =
    okHttpClientProvider.getOkHttpClient(BuildConfig.PIN_CERTIFICATE)
      .addInterceptor(connectivityInterceptor)
      .addInterceptor(headerInterceptor)
      .addInterceptor(okHttpLoggingInterceptor)
      .addInterceptor(chuckerInterceptor)
      .authenticator(sessionAuthenticator)
      .retryOnConnectionFailure(true)
      .followRedirects(false)
      .followSslRedirects(false)
      .connectTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .readTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .writeTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .build()

  @Provides
  @Singleton
  fun provideOkHttpCallFactory(okHttpClient: Lazy<OkHttpClient>): Call.Factory =
    Call.Factory { request ->
      okHttpClient.get().newCall(request)
    }

  @Provides
  @Singleton
  fun provideRetrofit(callFactory: Call.Factory, gsonConverterFactory: GsonConverterFactory): Retrofit =
    Retrofit.Builder()
      .baseUrl(BuildConfig.BASE_URL)
      .callFactory(callFactory)
      .addConverterFactory(gsonConverterFactory)
      .build()

  @Provides
  @Singleton
  fun provideServiceFactory(retrofit: Retrofit): ServiceFactory =
    ServiceFactory(retrofit)

  @Provides
  @Singleton
  fun provideSessionService(
    okHttpClientProvider: OkHttpClientProviderInterface,
    gsonConverterFactory: GsonConverterFactory
  ): SessionService {
    val refreshClient = okHttpClientProvider.getOkHttpClient(BuildConfig.PIN_CERTIFICATE)
      .connectTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .readTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .writeTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
      .build()

    return Retrofit.Builder()
      .baseUrl(BuildConfig.BASE_URL)
      .client(refreshClient)
      .addConverterFactory(gsonConverterFactory)
      .build()
      .create(SessionService::class.java)
  }
}
