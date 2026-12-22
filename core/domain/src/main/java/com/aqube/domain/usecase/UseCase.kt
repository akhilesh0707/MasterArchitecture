package com.aqube.domain.usecase

import com.aqube.domain.model.ErrorMessage
import com.aqube.domain.result.OutCome

interface UseCase<R> {
  suspend fun onSuccess(success: OutCome.Success<R>)
  suspend fun onEmpty()
  suspend fun onError(errorMessage: ErrorMessage)
}
