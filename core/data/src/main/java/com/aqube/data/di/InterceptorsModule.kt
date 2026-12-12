package com.aqube.data.di

import com.aqube.data.BuildConfig
import com.aqube.data.constants.ACCESS_TOKEN_TAG
import com.aqube.data.constants.CLIENT_ID_TAG
import com.aqube.data.constants.HEADER_INTERCEPTOR_TAG
import com.aqube.data.constants.LANGUAGE_TAG
import com.aqube.data.constants.OKHTTP_LOGGING_INTERCEPTOR_TAG
import com.aqube.data.interceptors.AUTHORIZATION_HEADER
import com.aqube.data.interceptors.CLIENT_ID_HEADER
import com.aqube.data.interceptors.HeaderInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor
import java.util.Locale
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class InterceptorsModule {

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
        // Remove header from log it build is not debug for sensitive data
        // Redact any header which contain sensitive data.
        if (!BuildConfig.DEBUG) {
            interceptor.redactHeader(CLIENT_ID_HEADER)
            interceptor.redactHeader(AUTHORIZATION_HEADER)
        }
        return interceptor
    }
}
