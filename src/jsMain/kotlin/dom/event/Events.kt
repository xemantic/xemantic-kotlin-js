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
import org.w3c.dom.events.FocusEvent
import org.w3c.dom.events.InputEvent
import org.w3c.dom.events.KeyboardEvent
import org.w3c.dom.events.KeyboardEventInit
import org.w3c.dom.events.MouseEvent

/**
 * Handles the click of the element being built.
 *
 * Like the other `on…` functions of this file, it sets the matching `on…` property of the element,
 * which only an HTML or an SVG element has, so it is available in the block of an element only:
 * a shadow root, a document fragment and a document are handled through their `node`
 * (e.g. `node.listen`), and so is an element of another namespace, like one of a plain XML document,
 * where the handler would silently never be called.
 */
public inline fun NodeBuilder<out Element>.onClick(
    crossinline block: (MouseEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onclick = {
        block(it)
    }
}

public inline fun NodeBuilder<out Element>.onSubmit(
    crossinline block: (Event) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onsubmit = {
        block(it)
    }
}

public inline fun NodeBuilder<out Element>.onInput(
    crossinline block: (InputEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().oninput = {
        block(it)
    }
}

/**
 * Handles the `change` of the element being built: a value committed by the user,
 * like a checkbox toggled, an option selected, or a text field left after editing.
 * For every keystroke in a text field use [onInput].
 */
public inline fun NodeBuilder<out Element>.onChange(
    crossinline block: (Event) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onchange = {
        block(it)
    }
}

/**
 * Handles a key pressed while the element being built, or one inside of it, has the focus,
 * like `Enter` sending a message or `Escape` closing a dialog:
 *
 * ```kotlin
 * textarea {
 *     onKeyDown {
 *         if (it.key == "Enter" && !it.shiftKey) {
 *             it.preventDefault()
 *             send(node.value)
 *         }
 *     }
 * }
 * ```
 */
public inline fun NodeBuilder<out Element>.onKeyDown(
    crossinline block: (KeyboardEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onkeydown = {
        block(it)
    }
}

/**
 * Handles a key released while the element being built, or one inside of it, has the focus.
 */
public inline fun NodeBuilder<out Element>.onKeyUp(
    crossinline block: (KeyboardEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onkeyup = {
        block(it)
    }
}

/**
 * Handles the element being built receiving the focus.
 * The `focus` event does not bubble, so the focus of an element inside is not reported.
 *
 * In a `body { }` block it handles the focus of the window instead, replacing its `window.onfocus`:
 * the browser reflects the `onfocus` of a body element on the window.
 */
public inline fun NodeBuilder<out Element>.onFocus(
    crossinline block: (FocusEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onfocus = {
        block(it)
    }
}

/**
 * Handles the element being built losing the focus, the usual moment to validate a field.
 * The `blur` event does not bubble, so the blur of an element inside is not reported.
 *
 * In a `body { }` block it handles the blur of the window instead, replacing its `window.onblur`
 * (so it runs whenever the user switches to another tab or window):
 * the browser reflects the `onblur` of a body element on the window.
 */
public inline fun NodeBuilder<out Element>.onBlur(
    crossinline block: (FocusEvent) -> Unit
) {
    node.unsafeCast<GlobalEventHandlers>().onblur = {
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
