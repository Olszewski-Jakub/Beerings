package com.sethlen.beerings

import app.cash.turbine.test
import at.florianschuster.control.createController
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class ControlIntegrationTest {
    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun reducesDispatchedAction() = runTest {
        val controller = backgroundScope.createController<Increment, Delta, Int>(
            initialState = 0,
            dispatcher = StandardTestDispatcher(testScheduler),
            mutator = { flowOf(Delta(1)) },
            reducer = { mutation, state -> state + mutation.amount },
        )

        controller.state.test {
            assertEquals(0, awaitItem())
            runCurrent()
            controller.dispatch(Increment)
            assertEquals(1, awaitItem())
        }
    }

    private data object Increment

    private data class Delta(val amount: Int)
}
