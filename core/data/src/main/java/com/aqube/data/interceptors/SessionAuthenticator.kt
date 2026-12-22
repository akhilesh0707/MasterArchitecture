package com.aqube.data.interceptors

import com.aqube.data.constants.DISPATCHER_IO_TAG
import com.aqube.data.service.SessionService
import com.aqube.data.source.DataSource.Companion.UNAUTHORISED
import com.aqube.protodatasource.manager.session.SessionDataStore
import javax.inject.Inject
import javax.inject.Named
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class SessionAuthenticator @Inject constructor(
  private val sessionDataStore: SessionDataStore,
  private val sessionService: SessionService,
  @Named(DISPATCHER_IO_TAG) private val ioDispatcher: CoroutineDispatcher
) : Authenticator {
  private val refreshMutex = Mutex()

  override fun authenticate(route: Route?, response: Response): Request? {
    if (hasPreviousUnauthorizedResponse(response)) return null

    val failedAccessToken = response.request.header(AUTHORIZATION_HEADER)
      ?.removePrefix(BEARER_PREFIX)
    return runBlocking(ioDispatcher) {
      refreshMutex.withLock {
        val currentAccessToken = sessionDataStore.getAccessToken()
        if (currentAccessToken.isNotBlank() && currentAccessToken != failedAccessToken) {
          response.request.withAccessToken(currentAccessToken)
        } else {
          refreshAccessToken(response.request)
        }
      }
    }
  }

  private suspend fun refreshAccessToken(request: Request): Request? {
    val refreshToken = sessionDataStore.getRefreshToken()
    if (refreshToken.isBlank()) return null

    val response = sessionService.getTokens(refreshToken)
    val tokens = response.takeIf { it.isSuccessful }?.body() ?: return null
    if (tokens.accessToken.isBlank()) return null

    sessionDataStore.setAccessToken(tokens.accessToken)
    if (tokens.refreshToken.isNotBlank()) {
      sessionDataStore.setRefreshToken(tokens.refreshToken)
    }
    return request.withAccessToken(tokens.accessToken)
  }

  private fun Request.withAccessToken(accessToken: String): Request =
    newBuilder()
      .header(AUTHORIZATION_HEADER, "$BEARER_PREFIX$accessToken")
      .build()

  private fun hasPreviousUnauthorizedResponse(response: Response): Boolean {
    var priorResponse = response.priorResponse
    while (priorResponse != null) {
      if (priorResponse.code == UNAUTHORISED) return true
      priorResponse = priorResponse.priorResponse
    }
    return false
  }
}
