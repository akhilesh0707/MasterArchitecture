package com.aqube.data.interceptors

import java.util.Locale
import okhttp3.Interceptor
import okhttp3.Response

const val AUTHORIZATION_HEADER = "Authorization"
const val ACCEPT_HEADER = "Accept"
const val CONTENT_TYPE_HEADER = "Content-Type"
const val ACCEPT_LANGUAGE_HEADER = "Accept-Language"
const val CLIENT_ID_HEADER = "Client-Id"
const val BEARER_PREFIX = "Bearer "

const val JSON = "application/json"
const val ENGLISH = "en-US"
const val HINDI = "hi-IN"

class HeaderInterceptor(
  private val clientId: String,
  private val accessTokenProvider: () -> String?,
  private val languageProvider: () -> Locale
) : Interceptor {
  override fun intercept(chain: Interceptor.Chain): Response {
    val request = chain.request()
    val language =
      if (languageProvider().language == Locale.ENGLISH.language) {
        ENGLISH
      } else {
        HINDI
      }

    val builder =
      request.newBuilder()
        .addHeader(CLIENT_ID_HEADER, clientId)
        .addHeader(ACCEPT_HEADER, JSON)
        .addHeader(CONTENT_TYPE_HEADER, JSON)
        .addHeader(ACCEPT_LANGUAGE_HEADER, language)

    accessTokenProvider()?.takeIf { it.isNotBlank() }?.let { token ->
      builder.header(AUTHORIZATION_HEADER, "$BEARER_PREFIX$token")
    }

    return chain.proceed(builder.build())
  }
}
