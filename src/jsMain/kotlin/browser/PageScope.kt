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

import com.xemantic.kotlin.js.event.listen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.job
import org.w3c.dom.PageTransitionEvent
import org.w3c.dom.Window

/**
 * The scope of a page: what an application launches its coroutines in, and collects its flows in,
 * for as long as the page lives. It is like a [MainScope][kotlinx.coroutines.MainScope],
 * cancelled when the page is gone for good, except that its dispatcher is immediate.
 *
 * Example:
 * ```kotlin
 * fun main() {
 *     val scope = pageScope()
 *     scope.launch {
 *         viewModel.state.collect { render(it) }
 *     }
 * }
 * ```
 *
 * A coroutine launched in this scope from outside any coroutine runs up to its first suspension
 * before `launch` returns, so a flow collected in it, like
 * [events][com.xemantic.kotlin.js.event.events], is listened to already in the next statement.
 * A coroutine launched from inside another coroutine of this scope starts only
 * when the launching one suspends.
 *
 * A coroutine which never suspends for real, like a loop calling only `yield()`,
 * does not let the browser render or handle input: suspend with `delay` there.
 *
 * A page the browser keeps in the back/forward cache is not gone: it comes back as it was left,
 * and has to go on collecting, so its scope stays active.
 *
 * @param window the window of the page.
 * @return the scope, which can also be cancelled earlier, and no longer listens to the [window] then.
 */
public fun pageScope(
    window: Window = kotlinx.browser.window
): CoroutineScope {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    val listening = window.listen<PageTransitionEvent>("pagehide") { event ->
        if (!event.persisted) scope.cancel()
    }
    scope.coroutineContext.job.invokeOnCompletion { listening.close() }
    return scope
}
