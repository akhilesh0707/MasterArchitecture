package com.aqube.data.service

import com.aqube.data.response.TokenResponse
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header

const val BASE_URL = "https://example.com/"
const val REFRESH_TOKEN = "refreshToken"

interface SessionService {
  @GET("${BASE_URL}Auth/GetSession")
  fun getTokens(@Header(REFRESH_TOKEN) token: String): Response<TokenResponse>

  @DELETE("${BASE_URL}Auth/DeleteSession")
  fun logout(@Header(REFRESH_TOKEN) token: String): Response<Unit>
}
