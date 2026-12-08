package com.sethlen.beerings

import android.app.Application
import com.sethlen.beerings.di.BeeringsBootstrap

class BeeringsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        BeeringsBootstrap.initialize(this, BuildConfig.DEBUG)
    }
}
