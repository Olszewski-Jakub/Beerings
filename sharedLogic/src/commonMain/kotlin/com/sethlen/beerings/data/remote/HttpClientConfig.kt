package com.sethlen.beerings.data.remote

import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.api.SendingRequest
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private const val CONNECT_TIMEOUT_MILLIS = 5_000L
private const val REQUEST_TIMEOUT_MILLIS = 15_000L
private const val SOCKET_TIMEOUT_MILLIS = 10_000L

private val retryableStatuses = setOf(
    HttpStatusCode.BadGateway,
    HttpStatusCode.ServiceUnavailable,
    HttpStatusCode.GatewayTimeout,
)

internal fun HttpClientConfig<*>.configureBeeringsClient(debug: Boolean) {
    expectSuccess = true
    followRedirects = false

    install(HttpsOnly)
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpRequestRetry) {
        noRetry()
        retryIf(maxRetries = 2) { request, response ->
            request.method == HttpMethod.Get && response.status in retryableStatuses
        }
        exponentialDelay(maxDelayMs = 2_000)
    }
    install(HttpTimeout) {
        connectTimeoutMillis = CONNECT_TIMEOUT_MILLIS
        requestTimeoutMillis = REQUEST_TIMEOUT_MILLIS
        socketTimeoutMillis = SOCKET_TIMEOUT_MILLIS
    }

    if (debug) {
        install(HttpDiagnostics)
    }
}

private val HttpsOnly = createClientPlugin("HttpsOnly") {
    on(SendingRequest) { request, _ ->
        require(request.url.protocol == URLProtocol.HTTPS) { "Discovery requests require HTTPS" }
    }
}

private val HttpDiagnostics = createClientPlugin("HttpDiagnostics") {
    onResponse { response ->
        println("Beerings HTTP response status ${response.status.value}")
    }
}
