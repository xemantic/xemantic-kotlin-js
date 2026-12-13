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

package com.xemantic.kotlin.js.event

import com.xemantic.kotlin.test.assert
import kotlinx.browser.document
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.w3c.dom.PageTransitionEvent
import org.w3c.dom.PageTransitionEventInit
import org.w3c.dom.EventInit
import org.w3c.dom.events.Event
import org.w3c.dom.events.EventTarget
import org.w3c.dom.events.MouseEvent
import org.w3c.dom.events.MouseEventInit
import kotlin.test.Test

class EventTargetsTest {

    @Test
    fun `should listen to events of the type given`() {
        // given
        val received = mutableListOf<String>()
        val target = document.createElement("div")
        target.listen<Event>("ping") { received += it.type }

        // when
        target.dispatchEvent(Event("ping"))
        target.dispatchEvent(Event("pong"))
        target.dispatchEvent(Event("ping"))

        // then
        assert(received == listOf("ping", "ping"))
    }

    @Test
    fun `should give the listener the event as the type it expects`() {
        // given
        var persisted: Boolean? = null
        val target = document.createElement("div")
        target.listen<PageTransitionEvent>("pagehide") { persisted = it.persisted }

        // when
        target.dispatchEvent(PageTransitionEvent("pagehide", PageTransitionEventInit(persisted = true)))

        // then
        assert(persisted == true)
    }

    @Test
    fun `should stop listening when closed`() {
        // given
        var count = 0
        val target = document.createElement("div")
        val listening = target.listen<Event>("ping") { count++ }
        target.dispatchEvent(Event("ping"))

        // when
        listening.close()
        target.dispatchEvent(Event("ping"))

        // then
        assert(count == 1)
    }

    @Test
    fun `should not receive events of descendants which do not bubble`() {
        // given
        var count = 0
        val parent = document.createElement("div")
        val child = parent.appendChild(document.createElement("div"))
        parent.listen<Event>("ping") { count++ }

        // when
        child.dispatchEvent(Event("ping"))

        // then
        assert(count == 0)
    }

    @Test
    fun `should receive events of descendants which do not bubble when capturing`() {
        // given
        var count = 0
        val parent = document.createElement("div")
        val child = parent.appendChild(document.createElement("div"))
        parent.listen<Event>("ping", capture = true) { count++ }

        // when
        child.dispatchEvent(Event("ping"))

        // then
        assert(count == 1)
    }

    @Test
    fun `should stop listening when closed while capturing`() {
        // given
        var count = 0
        val parent = document.createElement("div")
        val child = parent.appendChild(document.createElement("div"))
        val listening = parent.listen<Event>("ping", capture = true) { count++ }
        child.dispatchEvent(Event("ping"))

        // when
        listening.close()
        child.dispatchEvent(Event("ping"))

        // then
        assert(count == 1)
    }

    @Test
    fun `should listen to the first event only when listening once`() {
        // given
        var count = 0
        val target = document.createElement("div")
        val listening = target.listen<Event>("ping", once = true) { count++ }

        // when
        target.dispatchEvent(Event("ping"))
        target.dispatchEvent(Event("ping"))
        listening.close() // nothing to stop anymore

        // then
        assert(count == 1)
    }

    @Test
    fun `should prevent the default of an event when passive is not specified`() {
        // given
        val target = document.createElement("div")
        val event = Event("ping", EventInit(cancelable = true))
        target.listen<Event>("ping") { it.preventDefault() }

        // when
        target.dispatchEvent(event)

        // then
        assert(event.defaultPrevented)
    }

    @Test
    fun `should prevent the default of an event when not passive`() {
        // given
        val target = document.createElement("div")
        val event = Event("ping", EventInit(cancelable = true))
        target.listen<Event>("ping", passive = false) { it.preventDefault() }

        // when
        target.dispatchEvent(event)

        // then
        assert(event.defaultPrevented)
    }

    @Test
    fun `should not prevent the default of an event when passive`() {
        // given
        val target = document.createElement("div")
        val event = Event("ping", EventInit(cancelable = true))
        target.listen<Event>("ping", passive = true) { it.preventDefault() }

        // when
        target.dispatchEvent(event)

        // then
        assert(!event.defaultPrevented)
    }


    // events

    /**
     * Collects the [flow] in the background, listening before this function returns.
     */
    private fun <T> TestScope.collecting(flow: Flow<T>): List<T> {
        val collected = mutableListOf<T>()
        backgroundScope.launch(Dispatchers.Unconfined) {
            flow.collect { collected += it }
        }
        return collected
    }

    @Test
    fun `should emit events of the type given`() = runTest {
        // given
        val target = document.createElement("div")
        val events = collecting(target.events<Event>("ping"))

        // when
        target.dispatchEvent(Event("ping"))
        target.dispatchEvent(Event("pong"))
        target.dispatchEvent(Event("ping"))

        // then
        assert(events.map { it.type } == listOf("ping", "ping"))
    }

    @Test
    fun `should emit the event as the type expected`() = runTest {
        // given
        val target = document.createElement("div")
        val events = collecting(target.events<PageTransitionEvent>("pagehide"))

        // when
        target.dispatchEvent(PageTransitionEvent("pagehide", PageTransitionEventInit(persisted = true)))

        // then
        assert(events.map { it.persisted } == listOf(true))
    }

    @Test
    fun `should listen only while the events are collected`() = runTest {
        // given
        val calls = mutableListOf<String>()
        val target = js("({})")
        target.addEventListener = { type: String, _: dynamic -> calls += "add $type" }
        target.removeEventListener = { type: String, _: dynamic -> calls += "remove $type" }
        val events = target.unsafeCast<EventTarget>().events<Event>("ping")
        assert(calls.isEmpty())

        // when
        val collecting = launch(Dispatchers.Unconfined) { events.collect {} }

        // then
        assert(calls == listOf("add ping"))

        // when
        collecting.cancelAndJoin()

        // then
        assert(calls == listOf("add ping", "remove ping"))
    }

    @Test
    fun `should stop listening once the first event is taken`() = runTest {
        // given
        var count = 0
        val target = document.createElement("div")
        target.listen<Event>("ping") { count++ }
        val first = async(Dispatchers.Unconfined) {
            target.events<MouseEvent>("ping").first()
        }

        // when
        target.dispatchEvent(MouseEvent("ping", MouseEventInit(clientX = 1)))
        target.dispatchEvent(MouseEvent("ping", MouseEventInit(clientX = 2)))

        // then
        assert(first.await().clientX == 1)
        assert(count == 2)
    }

    @Test
    fun `should not emit events of descendants which do not bubble`() = runTest {
        // given
        val parent = document.createElement("div")
        val child = parent.appendChild(document.createElement("div"))
        val events = collecting(parent.events<Event>("ping"))

        // when
        child.dispatchEvent(Event("ping"))

        // then
        assert(events.isEmpty())
    }

    @Test
    fun `should emit events of descendants which do not bubble when capturing`() = runTest {
        // given
        val parent = document.createElement("div")
        val child = parent.appendChild(document.createElement("div"))
        val events = collecting(parent.events<Event>("ping", capture = true))

        // when
        child.dispatchEvent(Event("ping"))

        // then
        assert(events.size == 1)
    }

    @Test
    fun `should not lose events when the collector is slow`() = runTest {
        // given
        val ready = CompletableDeferred<Unit>()
        val collected = mutableListOf<Int>()
        val target = document.createElement("div")
        backgroundScope.launch(Dispatchers.Unconfined) {
            target.events<MouseEvent>("ping").collect {
                ready.await()
                collected += it.clientX
            }
        }

        // when
        repeat(1000) {
            target.dispatchEvent(MouseEvent("ping", MouseEventInit(clientX = it)))
        }
        ready.complete(Unit)

        // then
        assert(collected == List(1000) { it })
    }

    @Test
    fun `should not let the collector prevent the default of an event`() = runTest {
        // given
        val target = document.createElement("div")
        val event = Event("ping", EventInit(cancelable = true))
        backgroundScope.launch(Dispatchers.Unconfined) {
            target.events<Event>("ping").collect { it.preventDefault() }
        }

        // when
        target.dispatchEvent(event)

        // then
        assert(!event.defaultPrevented)
    }

    // typed shortcuts

    @Test
    fun `should emit events of the type each shortcut stands for`() = runTest {
        // given
        val target = document.createElement("div")
        val shortcuts = mapOf(
            "click" to target.clicks,
            "dblclick" to target.doubleClicks,
            "input" to target.inputs,
            "change" to target.changes,
            "keydown" to target.keyDowns,
            "keyup" to target.keyUps,
            "pointerdown" to target.pointerDowns,
            "pointermove" to target.pointerMoves,
            "pointerup" to target.pointerUps,
            "focus" to target.focuses,
            "blur" to target.blurs,
            "scroll" to target.scrolls,
            "resize" to target.resizes
        )
        val received = mutableListOf<String>()
        shortcuts.forEach { (type, events) ->
            backgroundScope.launch(Dispatchers.Unconfined) {
                events.collect { received += "$type: ${it.type}" }
            }
        }

        // when
        shortcuts.keys.forEach { target.dispatchEvent(Event(it)) }

        // then
        assert(received == shortcuts.keys.map { "$it: $it" })
    }

    @Test
    fun `should emit typed events from a shortcut`() = runTest {
        // given
        val target = document.createElement("div")
        val clicks = collecting(target.clicks)

        // when
        target.dispatchEvent(MouseEvent("click", MouseEventInit(clientX = 42)))

        // then
        assert(clicks.map { it.clientX } == listOf(42))
    }

}
