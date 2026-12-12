package com.aqube.login.data.requests

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class LoginRequestBody(
  @SerializedName("username")
  val username: String,
  @SerializedName("password")
  val password: String
)
