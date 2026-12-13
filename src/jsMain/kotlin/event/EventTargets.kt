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

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.callbackFlow
import org.w3c.dom.events.Event
import org.w3c.dom.events.EventTarget
import org.w3c.dom.events.FocusEvent
import org.w3c.dom.events.InputEvent
import org.w3c.dom.events.KeyboardEvent
import org.w3c.dom.events.MouseEvent
import org.w3c.dom.pointerevents.PointerEvent

/**
 * Listens to the events of the [type] dispatched to this target, like a window, a document, or an element.
 *
 * Example:
 * ```kotlin
 * val listening = button.listen<MouseEvent>("click") { event ->
 *     println("clicked at ${event.clientX}, ${event.clientY}")
 * }
 * listening.close() // when no longer interested
 * ```
 *
 * The options are those of `addEventListener`:
 * ```kotlin
 * window.listen<WheelEvent>("wheel", passive = false) { event ->
 *     event.preventDefault() // ignored otherwise, as the browser takes wheel listeners of a window for passive
 * }
 * ```
 *
 * @param E the type of the events of the [type], which is not checked: the [block] is given what the browser dispatches.
 * @param type the type of the events, like `click`.
 * @param capture whether to listen in the capture phase, where the events of the descendants
 *   of this target arrive before reaching them, also the events which do not bubble, like `focus`.
 * @param once whether to stop listening after the first event.
 * @param passive whether the [block] promises not to call [Event.preventDefault], which is ignored then.
 *   If `null`, the browser decides: listeners are not passive, except for the scroll-blocking events,
 *   like `wheel` or `touchmove`, of a window, a document, or a body.
 * @param block called with each event.
 * @return the listening, which stops when closed.
 */
public fun <E : Event> EventTarget.listen(
    type: String,
    capture: Boolean = false,
    once: Boolean = false,
    passive: Boolean? = null,
    block: (E) -> Unit
): AutoCloseable {
    val listener: (Event) -> Unit = { block(it.unsafeCast<E>()) }
    val options: dynamic = js("({})")
    options.capture = capture
    options.once = once
    if (passive != null) options.passive = passive
    addEventListener(type, listener, options)
    // a listener is identified by its capture flag too, so the removal has to repeat it
    return AutoCloseable { removeEventListener(type, listener, capture) }
}

/**
 * The events of the [type] dispatched to this target, as a flow.
 *
 * Example:
 * ```kotlin
 * button.events<MouseEvent>("click")
 *     .onEach { viewModel.submit() }
 *     .launchIn(scope)
 * ```
 *
 * The flow is cold: the target is listened to only while the flow is collected,
 * so cancelling the scope of the collector is all the cleanup needed.
 * Taking the first event replaces the `once` option of [listen]:
 * ```kotlin
 * val event = image.events<Event>("load").first()
 * ```
 *
 * The target is listened to once the collector has started, not once it is launched, and an event
 * dispatched in between is lost. A collector launched from outside any coroutine in
 * a [pageScope][com.xemantic.kotlin.js.browser.pageScope], or in any scope
 * of an immediate or unconfined dispatcher, has started when `launch` or `launchIn` returns.
 * In a scope of another dispatcher, like `MainScope()`, or when launched from inside a coroutine,
 * it starts later, and an event dispatched from the code right after, like with `focus()` or `click()`,
 * is lost.
 *
 * No event is lost when the collector is slow: the events are buffered without a limit.
 * Where only the latest event matters, conflate them:
 * ```kotlin
 * window.events<MouseEvent>("mousemove")
 *     .conflate()
 *     .collect { render(it.clientX, it.clientY) }
 * ```
 *
 * The collector usually receives an event after its dispatch is over, when it is too late
 * for [Event.preventDefault] or [Event.stopPropagation], and when [Event.currentTarget] is `null` already.
 * Therefore the flow listens passively, and [listen] is the function to use for intervening in the dispatch.
 *
 * @param E the type of the events of the [type], which is not checked: the flow emits what the browser dispatches.
 * @param type the type of the events, like `click`.
 * @param capture whether to listen in the capture phase, where the events of the descendants
 *   of this target arrive before reaching them, also the events which do not bubble, like `focus`.
 * @return the flow of events.
 */
public fun <E : Event> EventTarget.events(
    type: String,
    capture: Boolean = false
): Flow<E> = callbackFlow {
    val listening = listen<E>(type, capture = capture, passive = true) { trySend(it) }
    awaitClose { listening.close() }
}.buffer(Channel.UNLIMITED)

/** The `click` [events] of this target. */
public val EventTarget.clicks: Flow<MouseEvent> get() = events("click")

/** The `dblclick` [events] of this target. */
public val EventTarget.doubleClicks: Flow<MouseEvent> get() = events("dblclick")

/** The `input` [events] of this target, dispatched each time the value of a form control is edited. */
public val EventTarget.inputs: Flow<InputEvent> get() = events("input")

/** The `change` [events] of this target, dispatched when an edit of the value of a form control is committed. */
public val EventTarget.changes: Flow<Event> get() = events("change")

/** The `keydown` [events] of this target. */
public val EventTarget.keyDowns: Flow<KeyboardEvent> get() = events("keydown")

/** The `keyup` [events] of this target. */
public val EventTarget.keyUps: Flow<KeyboardEvent> get() = events("keyup")

/** The `pointerdown` [events] of this target. */
public val EventTarget.pointerDowns: Flow<PointerEvent> get() = events("pointerdown")

/** The `pointermove` [events] of this target, frequent enough to be worth conflating. */
public val EventTarget.pointerMoves: Flow<PointerEvent> get() = events("pointermove")

/** The `pointerup` [events] of this target. */
public val EventTarget.pointerUps: Flow<PointerEvent> get() = events("pointerup")

/** The `focus` [events] of this target, which do not bubble from its descendants. */
public val EventTarget.focuses: Flow<FocusEvent> get() = events("focus")

/** The `blur` [events] of this target, which do not bubble from its descendants. */
public val EventTarget.blurs: Flow<FocusEvent> get() = events("blur")

/** The `scroll` [events] of this target, frequent enough to be worth conflating. */
public val EventTarget.scrolls: Flow<Event> get() = events("scroll")

/** The `resize` [events] of this target, dispatched to a window only. */
public val EventTarget.resizes: Flow<Event> get() = events("resize")
