package com.sethlen.beerings.di

import android.content.Context
import io.ktor.client.engine.HttpClientEngineFactory
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.dsl.module

object BeeringsBootstrap {
    fun initialize(context: Context, debug: Boolean) {
        val applicationContext = context.applicationContext
        val platformModule = module {
            single<Context> { applicationContext }
            single<HttpClientEngineFactory<*>> { OkHttp }
        }
        startBeerings(platformModule, debug)
    }
}
