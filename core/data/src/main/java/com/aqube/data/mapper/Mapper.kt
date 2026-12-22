package com.aqube.data.mapper

import com.aqube.data.response.ErrorResponse
import com.aqube.domain.model.ErrorMessage

/**
 * Mapping [ErrorResponse] to [com.aqube.domain.model.ErrorMessage]
 */
fun ErrorResponse.toDomain(code: Int): ErrorMessage =
  ErrorMessage(
    code = code,
    message = errorMessage,
    errorFieldList = errorFieldList
  )
