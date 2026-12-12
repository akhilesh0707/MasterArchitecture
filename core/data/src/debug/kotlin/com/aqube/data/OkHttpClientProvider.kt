package com.aqube.data

import okhttp3.Dispatcher
import okhttp3.OkHttpClient
import java.security.SecureRandom
import java.security.cert.CertificateException
import java.security.cert.X509Certificate
import javax.net.ssl.SSLContext
import javax.net.ssl.X509TrustManager

class DebugOkHttpClientProvider : OkHttpClientProviderInterface {

    private val dispatcher = Dispatcher()

    @Suppress("CustomX509TrustManager", "TrustAllX509TrustManager")
    override fun getOkHttpClient(pin: String): OkHttpClient.Builder {
        val trustAllCerts = object : X509TrustManager {
            override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()

            @Throws(CertificateException::class)
            override fun checkClientTrusted(
                chain: Array<X509Certificate>,
                authType: String,
            ) = Unit

            @Throws(CertificateException::class)
            override fun checkServerTrusted(
                chain: Array<X509Certificate>,
                authType: String,
            ) = Unit
        }

        val sslContext = SSLContext.getInstance("TLS").apply {
            init(null, arrayOf(trustAllCerts), SecureRandom())
        }

        return OkHttpClient.Builder()
            .dispatcher(dispatcher)
            .sslSocketFactory(sslContext.socketFactory, trustAllCerts)
            .hostnameVerifier { _, _ -> true }
    }

    override fun cancelAllRequests() {
        dispatcher.cancelAll()
    }
}
