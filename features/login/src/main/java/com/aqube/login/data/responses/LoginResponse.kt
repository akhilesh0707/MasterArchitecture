package com.aqube.login.data.responses

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class LoginResponse(
  @SerializedName("id")
  val id: String = "",
  @SerializedName("fullName")
  val fullName: String = "",
  @SerializedName("email")
  val email: String = "",
  @SerializedName("photo")
  val photo: String? = null
)
