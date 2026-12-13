/*
 * Copyright 2026 Kazimierz Pogoda / Xemantic
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.xemantic.kotlin.js.browser

import com.xemantic.kotlin.js.event.events
import com.xemantic.kotlin.test.assert
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.w3c.dom.PageTransitionEvent
import org.w3c.dom.PageTransitionEventInit
import org.w3c.dom.Window
import org.w3c.dom.events.Event
import kotlin.test.Test

class PageScopeTest {

    @Test
    fun `should be active while the page is shown`() {
        // when
        val scope = pageScope()

        // then
        assert(scope.isActive)
        scope.cancel()
    }

    @Test
    fun `should start a coroutine before launch returns`() {
        // given
        val scope = pageScope()
        var started = false

        // when
        scope.launch { started = true }

        // then
        assert(started)
        scope.cancel()
    }

    @Test
    fun `should not lose an event dispatched right after its collector is launched`() {
        // given
        val scope = pageScope()
        val target = document.createElement("div")
        val received = mutableListOf<String>()

        // when
        target.events<Event>("ping")
            .onEach { received += it.type }
            .launchIn(scope)
        target.dispatchEvent(Event("ping"))

        // then
        assert(received == listOf("ping"))
        scope.cancel()
    }

    @Test
    fun `should be cancelled when the page is hidden for good`() {
        // given
        val scope = pageScope()

        // when
        window.dispatchEvent(PageTransitionEvent("pagehide", PageTransitionEventInit(persisted = false)))

        // then
        assert(!scope.isActive)
    }

    @Test
    fun `should no longer listen to the window once cancelled`() {
        // given
        val added = mutableListOf<String>()
        val removed = mutableListOf<String>()
        val window = js("({})")
        window.addEventListener = { type: String, _: dynamic -> added += type }
        window.removeEventListener = { type: String, _: dynamic -> removed += type }
        val scope = pageScope(window.unsafeCast<Window>())

        // when
        scope.cancel()

        // then
        assert(added == listOf("pagehide"))
        assert(removed == listOf("pagehide"))
    }

    @Test
    fun `should stay active when the page is kept in the back-forward cache`() {
        // given
        val scope = pageScope()

        // when
        window.dispatchEvent(PageTransitionEvent("pagehide", PageTransitionEventInit(persisted = true)))

        // then
        assert(scope.isActive)
        scope.cancel()
    }

}
