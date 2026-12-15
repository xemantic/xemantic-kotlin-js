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

package com.xemantic.kotlin.js.dom.html

import com.xemantic.kotlin.js.dom.NodeBuilder
import com.xemantic.kotlin.js.dom.aria.aria
import com.xemantic.kotlin.js.dom.aria.label
import org.w3c.dom.HTMLElement

/**
 * Tells what the element is where no text of its own does, like a button of only an icon:
 * to a screen reader by the `aria-label`, and to the pointer staying on it by the `title`.
 *
 * ```kotlin
 * button {
 *     labelled("Close dialog")
 *     icon("close")
 * }
 * ```
 *
 * Calling it again replaces both, so it can follow a state:
 *
 * ```kotlin
 * button {
 *     expanded.onEach {
 *         labelled(if (it) "Collapse all" else "Expand all")
 *     }.launchIn(scope)
 * }
 * ```
 *
 * @param label what the element is.
 */
public fun HTMLElement.labelled(label: String) {
    aria.label = label
    title = label
}

/**
 * Tells what the element being built is, see [HTMLElement.labelled].
 *
 * @param label what the element is.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun NodeBuilder<out HTMLElement>.labelled(
    label: String
): Unit = node.labelled(label)
