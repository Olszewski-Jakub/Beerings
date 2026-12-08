package com.sethlen.beerings

import kotlin.test.Test
import kotlin.test.assertEquals

class SharedLogicAndroidHostTest {

    @Test
    fun formatsGreeting() {
        assertEquals("Hello, Beerings!", sayHello("Beerings"))
    }
}
