package com.aqube.protodatasource.manager.session

import androidx.datastore.core.DataStore
import com.aqube.proto.Session
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SessionDataStoreImp(private val sessionDataStore: DataStore<Session>) : SessionDataStore {
  override suspend fun setAccessToken(accessToken: String) {
    sessionDataStore.updateData { session ->
      session.toBuilder().setAccessToken(accessToken).build()
    }
  }

  override suspend fun setRefreshToken(refreshToken: String) {
    sessionDataStore.updateData { session ->
      session.toBuilder().setRefreshToken(refreshToken).build()
    }
  }

  override suspend fun setUserId(userId: String) {
    sessionDataStore.updateData { session ->
      session.toBuilder().setUserid(userId).build()
    }
  }

  override suspend fun getAccessToken(): String =
    sessionDataStore.data.first().accessToken

  override fun getAccessTokenFlow(): Flow<String> =
    sessionDataStore.data.map { session ->
      session.accessToken
    }

  override suspend fun getRefreshToken(): String =
    sessionDataStore.data.first().refreshToken

  override fun getRefreshTokenFlow(): Flow<String> =
    sessionDataStore.data.map { session ->
      session.refreshToken
    }

  override suspend fun getUserId(): String =
    sessionDataStore.data.first().userid

  override fun getUserIdFlow(): Flow<String> =
    sessionDataStore.data.map { session ->
      session.userid
    }
}
