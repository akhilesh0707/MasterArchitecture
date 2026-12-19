package com.aqube.protodatasource.di

import android.content.Context
import androidx.datastore.core.DataStore
import com.aqube.proto.Preferences
import com.aqube.proto.Session
import com.aqube.protodatasource.factory.preferencesDataStore
import com.aqube.protodatasource.factory.sessionDataStore
import com.aqube.protodatasource.manager.preferences.PreferencesDataStore
import com.aqube.protodatasource.manager.preferences.PreferencesDataStoreImp
import com.aqube.protodatasource.manager.session.SessionDataStore
import com.aqube.protodatasource.manager.session.SessionDataStoreImp
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ProtoDataStoreModule {

  @Provides
  @Singleton
  fun provideSessionProtoDataStore(@ApplicationContext context: Context): DataStore<Session> =
    context.sessionDataStore

  @Provides
  @Singleton
  fun providePreferencesProtoDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
    context.preferencesDataStore

  @Provides
  @Singleton
  fun provideSessionDataStoreManger(sessionDataStore: DataStore<Session>): SessionDataStore =
    SessionDataStoreImp(sessionDataStore)

  @Provides
  @Singleton
  fun providePreferencesDataStoreManger(preferencesDataStore: DataStore<Preferences>): PreferencesDataStore =
    PreferencesDataStoreImp(preferencesDataStore)
}
