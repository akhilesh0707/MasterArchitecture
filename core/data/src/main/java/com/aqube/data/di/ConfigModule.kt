package com.aqube.data.di

import com.aqube.data.constants.ACCESS_TOKEN_TAG
import com.aqube.data.constants.CLIENT_ID_TAG
import com.aqube.data.constants.LANGUAGE_TAG
import com.aqube.data.constants.USER_ID_TAG
import com.aqube.protodatasource.manager.preferences.PreferencesDataStore
import com.aqube.protodatasource.manager.session.SessionDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import java.util.Locale
import java.util.UUID
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ConfigModule {

  @Provides
  @Singleton
  @Named(USER_ID_TAG)
  fun provideUserId(sessionDataStore: SessionDataStore): () -> String {
    val userId = runBlocking { sessionDataStore.getUserId() }
    return { userId }
  }

  @Provides
  @Singleton
  @Named(LANGUAGE_TAG)
  fun provideLanguage(preferencesDataStore: PreferencesDataStore): @JvmSuppressWildcards () -> Locale {
    val language = runBlocking { preferencesDataStore.getLanguage() }
    val locale = language
      .takeIf(String::isNotBlank)
      ?.let(Locale::forLanguageTag)
      ?.takeIf { it.language.isNotEmpty() }
      ?: Locale.ENGLISH
    return { locale }
  }

  @Provides
  @Singleton
  @Named(ACCESS_TOKEN_TAG)
  fun provideAccessToken(sessionDataStore: SessionDataStore): () -> String {
    val accessToken = runBlocking { sessionDataStore.getAccessToken() }
    return { accessToken }
  }

  @Provides
  @Singleton
  @Named(CLIENT_ID_TAG)
  fun provideClientId(): String {
    return UUID.randomUUID().toString()
  }
}
