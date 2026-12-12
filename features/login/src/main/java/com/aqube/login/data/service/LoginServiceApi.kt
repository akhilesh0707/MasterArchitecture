package com.aqube.login.data.service

import com.aqube.login.data.requests.LoginRequestBody
import com.aqube.login.data.responses.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

const val EMAIL = "email"

interface LoginServiceApi {
  @POST("auth/login")
  suspend fun login(@Body loginRequestBody: LoginRequestBody): Response<LoginResponse>

  @POST("auth/forgetPassword")
  suspend fun forgetPassword(@Query(EMAIL) email: String): Response<Unit>
}
