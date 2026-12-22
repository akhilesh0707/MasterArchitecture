package com.aqube.data.result

import com.aqube.domain.model.ErrorMessage

interface UseCase<R> {
  suspend fun onSuccess(success: OutCome.Success<R>)
  suspend fun onEmpty()
  suspend fun onError(errorMessage: ErrorMessage)
}
