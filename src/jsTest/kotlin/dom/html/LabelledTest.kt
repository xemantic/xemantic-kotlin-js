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

import com.xemantic.kotlin.js.dom.nodes
import com.xemantic.kotlin.test.sameAsHtml
import com.xemantic.markanywhere.js.toSemanticEvents
import com.xemantic.markanywhere.render.renderHtml
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class LabelledTest {

    @Test
    fun `should set aria-label and title of element being built`() = runTest {
        // when
        val button = nodes.button {
            labelled("Close dialog")
            +"X"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-label="Close dialog" title="Close dialog">X</button>
        """.trimIndent()
    }

    @Test
    fun `should set aria-label and title directly on element`() = runTest {
        // given
        val button = nodes.button { +"X" }

        // when
        button.labelled("Close dialog")

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-label="Close dialog" title="Close dialog">X</button>
        """.trimIndent()
    }

    @Test
    fun `should replace aria-label and title when labelled again`() = runTest {
        // given
        val button = nodes.button {
            labelled("Expand all")
            +"X"
        }

        // when
        button.labelled("Collapse all")

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-label="Collapse all" title="Collapse all">X</button>
        """.trimIndent()
    }

}
