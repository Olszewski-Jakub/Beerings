package com.sethlen.beerings.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module

internal fun startBeerings(platformModule: Module, debug: Boolean) {
    startKoin {
        modules(platformModule, networkModule(debug))
    }
}
