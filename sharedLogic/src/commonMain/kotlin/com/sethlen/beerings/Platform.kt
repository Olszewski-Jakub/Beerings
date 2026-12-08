package com.sethlen.beerings

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
