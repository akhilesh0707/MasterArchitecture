package com.aqube.data.di

import com.aqube.data.BuildConfig
import com.aqube.data.OkHttpClientProvider
import com.aqube.data.constants.HEADER_INTERCEPTOR_TAG
import com.aqube.data.constants.OKHTTP_LOGGING_INTERCEPTOR_TAG
import com.aqube.data.constants.OKHTTP_TIMEOUT_SECONDS_TAG
import com.aqube.data.okhttp.OkHttpClientProviderInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Call
import okhttp3.Interceptor
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClientProvider(): OkHttpClientProviderInterface =
        OkHttpClientProvider()

    @Provides
    @Singleton
    fun provideOkHttpCallFactory(
        @Named(OKHTTP_LOGGING_INTERCEPTOR_TAG) okHttpLoggingInterceptor: Interceptor,
        @Named(HEADER_INTERCEPTOR_TAG) headerInterceptor: Interceptor,
        okHttpClientProvider: OkHttpClientProviderInterface
    ): Call.Factory =
        okHttpClientProvider.getOkHttpClient(BuildConfig.PIN_CERTIFICATE)
            .addInterceptor(okHttpLoggingInterceptor)
            .addInterceptor(headerInterceptor)
            .retryOnConnectionFailure(true)
            .followRedirects(false)
            .followSslRedirects(false)
            .connectTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
            .readTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
            .writeTimeout(OKHTTP_TIMEOUT_SECONDS_TAG, TimeUnit.SECONDS)
            .build()
}
