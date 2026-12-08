package com.sethlen.beerings.di

import com.sethlen.beerings.data.remote.configureBeeringsClient
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngineFactory
import org.koin.core.module.dsl.onClose
import org.koin.core.module.dsl.withOptions
import org.koin.dsl.module

internal fun networkModule(debug: Boolean) = module {
    single {
        HttpClient(get<HttpClientEngineFactory<*>>()) {
            configureBeeringsClient(debug)
        }
    } withOptions {
        onClose { client -> client?.close() }
    }
}
