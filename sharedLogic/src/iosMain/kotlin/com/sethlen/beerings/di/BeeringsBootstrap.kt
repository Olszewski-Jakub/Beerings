package com.sethlen.beerings.di

import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.darwin.Darwin
import org.koin.dsl.module

object BeeringsBootstrap {
    fun initialize(debug: Boolean) {
        val platformModule = module {
            single<HttpClientEngineFactory<*>> { Darwin }
        }
        startBeerings(platformModule, debug)
    }
}
