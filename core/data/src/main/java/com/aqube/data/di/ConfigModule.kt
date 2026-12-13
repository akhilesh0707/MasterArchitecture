package com.aqube.data.di

import com.aqube.data.constants.ACCESS_TOKEN_TAG
import com.aqube.data.constants.CLIENT_ID_TAG
import com.aqube.data.constants.LANGUAGE_TAG
import com.aqube.data.constants.USER_ID_TAG
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.Locale
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ConfigModule {

  @Provides
  @Singleton
  @Named(USER_ID_TAG)
  fun provideUserId(): () -> String {
    return { "" } // TODO Update it later to make this dynamic
  }

  @Provides
  @Singleton
  @Named(LANGUAGE_TAG)
  fun provideLanguage(): () -> Locale {
    return { Locale.ENGLISH } // TODO Update it later to make this dynamic
  }

  @Provides
  @Singleton
  @Named(ACCESS_TOKEN_TAG)
  fun provideAccessToken(): () -> String {
    return { "" } // TODO Update it later to make this dynamic
  }

  @Provides
  @Singleton
  @Named(CLIENT_ID_TAG)
  fun provideClientId(): String {
    return "" // TODO Update it later to make this dynamic
  }
}
