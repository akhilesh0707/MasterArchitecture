package com.aqube.data.response
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ErrorResponse(
  @SerializedName("errorCode")
  val errorCode: String = "",
  @SerializedName("errorMessage")
  val errorMessage: String = "",
  @SerializedName("errorFieldList")
  val errorFieldList: List<String> = emptyList(),
)
