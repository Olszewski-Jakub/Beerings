package com.sethlen.beerings.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class HttpClientConfigTest {
    @Test
    fun retriesTransientReadAndDecodesJson() = runTest {
        val client = HttpClient(MockEngine) {
            configureBeeringsClient(debug = false)
            engine {
                addHandler { respond("", HttpStatusCode.ServiceUnavailable) }
                addHandler {
                    respond(
                        content = """{"name":"Sample","extra":true}""",
                        headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString()),
                    )
                }
            }
        }

        client.use {
            val result: SampleResponse = it.get("https://example.test/").body()
            assertEquals(SampleResponse("Sample"), result)
        }
    }

    @Test
    fun failsAfterTwoRetriesAndDoesNotRetryWrites() = runTest {
        var requests = 0
        val client = HttpClient(MockEngine) {
            configureBeeringsClient(debug = false)
            engine {
                addHandler {
                    requests++
                    respond("", HttpStatusCode.ServiceUnavailable)
                }
            }
        }

        client.use {
            assertFailsWith<ServerResponseException> { it.get("https://example.test/") }
            assertEquals(3, requests)
            assertFailsWith<ServerResponseException> { it.post("https://example.test/") }
            assertEquals(4, requests)
        }
    }

    @Test
    fun rejectsCleartextBeforeSending() = runTest {
        val client = HttpClient(MockEngine) {
            configureBeeringsClient(debug = false)
            engine {
                addHandler { error("Cleartext request reached the engine") }
            }
        }

        client.use {
            assertFailsWith<IllegalArgumentException> { it.get("http://example.test/") }
        }
    }

    @Serializable
    private data class SampleResponse(val name: String)
}
