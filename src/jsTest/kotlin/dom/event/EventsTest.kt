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

package com.xemantic.kotlin.js.dom.event

import com.xemantic.kotlin.js.dom.html.body
import com.xemantic.kotlin.js.dom.html.button
import com.xemantic.kotlin.js.dom.html.div
import com.xemantic.kotlin.js.dom.html.form
import com.xemantic.kotlin.js.dom.html.input
import com.xemantic.kotlin.js.dom.nodes
import com.xemantic.kotlin.js.dom.plus
import com.xemantic.kotlin.test.assert
import kotlinx.browser.document
import kotlinx.browser.window
import com.xemantic.kotlin.test.have
import com.xemantic.kotlin.test.should
import org.w3c.dom.OPEN
import org.w3c.dom.ShadowRootInit
import org.w3c.dom.ShadowRootMode
import org.w3c.dom.events.Event
import org.w3c.dom.events.FocusEvent
import org.w3c.dom.events.InputEvent
import org.w3c.dom.events.KeyboardEvent
import org.w3c.dom.events.KeyboardEventInit
import org.w3c.dom.events.MouseEvent
import kotlin.test.Test

class EventsTest {

    @Test
    fun `should handle onClick event`() {
        // given
        var clicked = false
        val button = nodes.button {
            onClick { clicked = true }
            +"Click me"
        }

        // when
        button.click()

        // then
        assert(clicked)
    }

    @Test
    fun `should receive MouseEvent in onClick handler`() {
        // given
        var receivedEvent: MouseEvent? = null
        val button = nodes.button {
            onClick { receivedEvent = it }
            +"Click me"
        }

        // when
        button.click()

        // then
        assert(receivedEvent!!.type == "click")
    }

    @Test
    fun `should handle onSubmit event`() {
        // given
        var submitted = false
        val form = nodes.form {
            onSubmit {
                it.preventDefault()
                submitted = true
            }
        }

        // when
        form.dispatchEvent(Event("submit"))

        // then
        assert(submitted)
    }

    @Test
    fun `should handle onInput event`() {
        // given
        var inputReceived = false
        val input = nodes.input(type = "text") {
            onInput { inputReceived = true }
        }

        // when
        input.dispatchEvent(Event("input"))

        // then
        assert(inputReceived)
    }

    @Test
    fun `should handle onInput event on parent element`() {
        // given
        var inputValue = ""
        val div = nodes.div {
            input(type = "text", name = "test") {
                onInput { inputValue = node.value }
            }
        }

        // when
        val input = div.querySelector("input")!!
        js("input.value = 'hello'")
        input.dispatchEvent(InputEvent("input"))

        // then
        assert(inputValue == "hello")
    }

    @Test
    fun `should handle onChange event`() {
        // given
        var checked = false
        val checkbox = nodes.input(type = "checkbox") {
            onChange { checked = node.checked }
        }

        // when
        checkbox.checked = true
        checkbox.dispatchEvent(Event("change"))

        // then
        assert(checked)
    }

    @Test
    fun `should handle onKeyDown event`() {
        // given
        var key: String? = null
        val input = nodes.input(type = "text") {
            onKeyDown { key = it.key }
        }

        // when
        input.keyDown("Enter")

        // then
        assert(key == "Enter")
    }

    @Test
    fun `should prevent the default of a keydown in onKeyDown handler`() {
        // given
        val input = nodes.input(type = "text") {
            onKeyDown {
                if (it.key == "Enter") it.preventDefault()
            }
        }

        // when
        val enter = input.keyDown("Enter")
        val escape = input.keyDown("Escape")

        // then
        assert(enter.defaultPrevented)
        assert(!escape.defaultPrevented)
    }

    @Test
    fun `should handle onKeyUp event`() {
        // given
        var key: String? = null
        val input = nodes.input(type = "text") {
            onKeyUp { key = it.key }
        }

        // when
        input.dispatchEvent(KeyboardEvent("keyup", KeyboardEventInit(key = "a")))

        // then
        assert(key == "a")
    }

    @Test
    fun `should handle onFocus event`() {
        // given
        var received: FocusEvent? = null
        val input = nodes.input(type = "text") {
            onFocus { received = it }
        }

        // when
        input.dispatchEvent(FocusEvent("focus"))

        // then
        assert(received!!.type == "focus")
    }

    @Test
    fun `should handle onBlur event`() {
        // given
        var received: FocusEvent? = null
        val input = nodes.input(type = "text") {
            onBlur { received = it }
        }

        // when
        input.dispatchEvent(FocusEvent("blur"))

        // then
        assert(received!!.type == "blur")
    }

    @Test
    fun `should replace the handler set before by the same on function`() {
        // given
        var first = 0
        var second = 0
        val button = nodes.button {
            onClick { first++ }
            onClick { second++ }
        }

        // when
        button.click()

        // then
        assert(first == 0)
        assert(second == 1)
    }

    @Test
    fun `should not handle the event of an element which is neither an HTML nor an SVG one`() {
        // given
        var clicked = false
        val element = document.implementation.createDocument(
            namespace = null,
            qualifiedName = "root"
        ).documentElement!!
        element + {
            onClick { clicked = true }
        }

        // when
        element.dispatchEvent(Event("click"))

        // then
        assert(!clicked) // such an element has no onclick, a limitation stated in the KDoc
    }

    @Test
    fun `should handle the focus of the window in onFocus of a body`() {
        // given
        val previous = window.onfocus
        try {
            var received: Event? = null
            val body = nodes.body {
                onFocus { received = it }
            }

            // when
            body.dispatchEvent(FocusEvent("focus"))
            val ofBody = received
            window.dispatchEvent(FocusEvent("focus"))

            // then
            assert(ofBody == null) // the browser reflects it on the window, as stated in the KDoc
            assert(received!!.type == "focus")
        } finally {
            window.onfocus = previous
        }
    }

    @Test
    fun `should handle the blur of the window in onBlur of a body`() {
        // given
        val previous = window.onblur
        try {
            var received: Event? = null
            val body = nodes.body {
                onBlur { received = it }
            }

            // when
            body.dispatchEvent(FocusEvent("blur"))
            val ofBody = received
            window.dispatchEvent(FocusEvent("blur"))

            // then
            assert(ofBody == null) // the browser reflects it on the window, as stated in the KDoc
            assert(received!!.type == "blur")
        } finally {
            window.onblur = previous
        }
    }

    @Test
    fun `should dispatch a keydown of the key which bubbles`() {
        // given
        var received: KeyboardEvent? = null
        val div = nodes.div {
            button { +"Press me" }
        }
        div.onkeydown = { received = it }

        // when
        val event = div.querySelector("button")!!.keyDown("Enter")

        // then
        assert(received === event)
        event should {
            have(type == "keydown")
            have(key == "Enter")
            have(!defaultPrevented)
        }
    }

    @Test
    fun `should dispatch a keydown which leaves the shadow root`() {
        // given
        var received: KeyboardEvent? = null
        val host = nodes.div()
        val shadowRoot = host.attachShadow(ShadowRootInit(mode = ShadowRootMode.OPEN))
        shadowRoot + {
            button { +"Press me" }
        }
        host.onkeydown = { received = it }

        // when
        val event = shadowRoot.querySelector("button")!!.keyDown("Escape")

        // then
        assert(received === event)
    }

    @Test
    fun `should tell that a handler prevented the default of the keydown dispatched`() {
        // given
        val button = nodes.button()
        button.onkeydown = { it.preventDefault() }

        // when
        val event = button.keyDown(" ")

        // then
        assert(event.defaultPrevented)
    }

}
