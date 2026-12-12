package com.aqube.data

import androidx.compose.ui.text.intl.Locale
import okhttp3.Interceptor
import okhttp3.Response

class HeaderInterceptor(
    private val clientId: String,
    private val accessTokenProvide: () -> String?,
    private val languageProvider: ()-> Locale

    ) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        TODO("Not yet implemented")
    }
}
