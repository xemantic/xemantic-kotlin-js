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

import com.xemantic.kotlin.js.dom.NodeBuilder
import org.w3c.dom.Element
import org.w3c.dom.GlobalEventHandlers
import org.w3c.dom.events.Event
import org.w3c.dom.events.InputEvent
import org.w3c.dom.events.KeyboardEvent
import org.w3c.dom.events.KeyboardEventInit
import org.w3c.dom.events.MouseEvent

public inline fun NodeBuilder<*>.onClick(
    crossinline block: (MouseEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onclick = {
        block(it)
    }
}

public inline fun NodeBuilder<*>.onSubmit(
    crossinline block: (Event) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onsubmit = {
        block(it)
    }
}

public inline fun NodeBuilder<*>.onInput(
    crossinline block: (InputEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().oninput = {
        block(it)
    }
}

/**
 * Dispatches a `keydown` of the [key] to this element, bubbling, cancelable and composed
 * (crossing the boundary of a shadow root), as the one of a real key is.
 * It is to a key what `click()` is to a click, mostly of use in a test:
 *
 * ```kotlin
 * val event = button.keyDown("Enter")
 * assert(event.defaultPrevented)
 * ```
 *
 * No `keyup` follows, and the browser does nothing by default to an event dispatched by a script:
 * no character is typed, and the page does not scroll.
 *
 * @param key the [key](https://developer.mozilla.org/en-US/docs/Web/API/KeyboardEvent/key) pressed,
 *   like `Enter`, or ` ` for the space.
 * @return the event dispatched, telling whether a handler prevented its default.
 */
public fun Element.keyDown(key: String): KeyboardEvent = KeyboardEvent(
    type = "keydown",
    eventInitDict = KeyboardEventInit(key = key, bubbles = true, cancelable = true, composed = true)
).also { dispatchEvent(it) }
