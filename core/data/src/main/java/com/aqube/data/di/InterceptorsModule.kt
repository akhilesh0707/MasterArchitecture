package com.aqube.data.di

import android.content.Context
import com.aqube.data.BuildConfig
import com.aqube.data.connectivity.NetworkMonitorInterface
import com.aqube.data.constants.ACCESS_TOKEN_TAG
import com.aqube.data.constants.CHUCKER_INTERCEPTOR_TAG
import com.aqube.data.constants.CLIENT_ID_TAG
import com.aqube.data.constants.CONNECTIVITY_INTERCEPTOR_TAG
import com.aqube.data.constants.HEADER_INTERCEPTOR_TAG
import com.aqube.data.constants.LANGUAGE_TAG
import com.aqube.data.constants.OKHTTP_LOGGING_INTERCEPTOR_TAG
import com.aqube.data.interceptors.AUTHORIZATION_HEADER
import com.aqube.data.interceptors.CLIENT_ID_HEADER
import com.aqube.data.interceptors.ConnectivityInterceptor
import com.aqube.data.interceptors.HeaderInterceptor
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.chuckerteam.chucker.api.RetentionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.util.Locale
import javax.inject.Named
import javax.inject.Singleton
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor

@Module
@InstallIn(SingletonComponent::class)
class InterceptorsModule {

  @Provides
  @Singleton
  @Named(CONNECTIVITY_INTERCEPTOR_TAG)
  fun provideConnectivityInterceptor(networkMonitor: NetworkMonitorInterface): Interceptor =
    ConnectivityInterceptor(networkMonitor)

  @Provides
  @Singleton
  @Named(HEADER_INTERCEPTOR_TAG)
  fun provideHeaderInterceptor(
    @Named(CLIENT_ID_TAG) clientId: String,
    @Named(ACCESS_TOKEN_TAG) accessToken: () -> String,
    @Named(LANGUAGE_TAG) language: () -> Locale
  ): Interceptor =
    HeaderInterceptor(
      clientId = clientId,
      accessTokenProvider = accessToken,
      languageProvider = language
    )

  @Provides
  @Singleton
  @Named(OKHTTP_LOGGING_INTERCEPTOR_TAG)
  fun provideOkHttpLoggingInterceptor(): Interceptor {
    val interceptor = HttpLoggingInterceptor()
    interceptor.level = if (BuildConfig.DEBUG) {
      HttpLoggingInterceptor.Level.BODY
    } else {
      HttpLoggingInterceptor.Level.NONE
    }
    interceptor.redactHeader(CLIENT_ID_HEADER)
    interceptor.redactHeader(AUTHORIZATION_HEADER)
    return interceptor
  }

  @Provides
  @Singleton
  @Named(CHUCKER_INTERCEPTOR_TAG)
  fun provideChuckerInterceptor(@ApplicationContext context: Context): Interceptor {
    val chuckerCollector = ChuckerCollector(
      context = context,
      showNotification = true,
      retentionPeriod = RetentionManager.Period.ONE_HOUR
    )

    return ChuckerInterceptor.Builder(context)
      .collector(chuckerCollector)
      .maxContentLength(250_000L)
      .redactHeaders(AUTHORIZATION_HEADER)
      .alwaysReadResponseBody(true)
      .build()
  }
}
