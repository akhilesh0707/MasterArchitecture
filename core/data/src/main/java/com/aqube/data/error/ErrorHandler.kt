package com.aqube.data.error

import com.aqube.data.response.ErrorResponse
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException

// Creating default error response
fun getDefaultErrorResponse() =
  ErrorResponse(
    errorCode = "",
    errorMessage = "",
    errorFieldList = emptyList()
  )

// Getting error response from error body "String"
fun getErrorResponse(gson: Gson, errorBodyString: String?): ErrorResponse {
  if (errorBodyString.isNullOrBlank()) return getDefaultErrorResponse()
  return try {
    gson.fromJson(errorBodyString, ErrorResponse::class.java) ?: getDefaultErrorResponse()
  } catch (_: JsonSyntaxException) {
    getDefaultErrorResponse()
  }
}
