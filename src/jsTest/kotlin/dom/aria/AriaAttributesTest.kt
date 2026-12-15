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

package com.xemantic.kotlin.js.dom.aria

import com.xemantic.kotlin.js.dom.html.*
import com.xemantic.kotlin.js.dom.nodes
import com.xemantic.kotlin.test.assert
import com.xemantic.kotlin.test.have
import com.xemantic.kotlin.test.sameAsHtml
import com.xemantic.kotlin.test.should
import com.xemantic.markanywhere.js.toSemanticEvents
import com.xemantic.markanywhere.render.renderHtml
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class AriaAttributesTest {

    // region role

    @Test
    fun `should set role attribute on element`() = runTest {
        // when
        val div = nodes.div {
            role = "alert"
            +"Error message"
        }

        // then
        div.toSemanticEvents().renderHtml() sameAsHtml """
            <div role="alert">
              Error message
            </div>
        """.trimIndent()
    }

    @Test
    fun `should get role attribute from element`() = runTest {
        // given
        val div = nodes.div {
            role = "alert"
        }

        // then
        assert(div.role == "alert")
    }

    @Test
    fun `should set role attribute directly on element`() = runTest {
        // given
        val div = nodes.div()

        // when
        div.role = "status"

        // then
        div.toSemanticEvents().renderHtml() sameAsHtml """
            <div role="status">
            </div>
        """.trimIndent()
    }

    // endregion

    // region aria-label

    @Test
    fun `should set aria-label attribute on element`() = runTest {
        // when
        val button = nodes.button {
            aria.label = "Close dialog"
            +"X"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-label="Close dialog">X</button>
        """.trimIndent()
    }

    // endregion

    // region aria-hidden

    @Test
    fun `should set aria-hidden attribute to true`() = runTest {
        // when
        val span = nodes.span {
            aria.hidden = true
            +"decorative"
        }

        // then
        span.toSemanticEvents().renderHtml() sameAsHtml """
            <span aria-hidden="true">decorative</span>
        """.trimIndent()
    }

    @Test
    fun `should set aria-hidden attribute to false`() = runTest {
        // when
        val span = nodes.span {
            aria.hidden = false
            +"visible"
        }

        // then
        span.toSemanticEvents().renderHtml() sameAsHtml """
            <span aria-hidden="false">visible</span>
        """.trimIndent()
    }

    // endregion

    // region aria-disabled

    @Test
    fun `should set aria-disabled attribute to true`() = runTest {
        // when
        val button = nodes.button {
            aria.disabled = true
            +"Save"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-disabled="true">Save</button>
        """.trimIndent()
    }

    @Test
    fun `should set aria-disabled attribute to false`() = runTest {
        // when
        val button = nodes.button {
            aria.disabled = false
            +"Save"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-disabled="false">Save</button>
        """.trimIndent()
    }

    // endregion

    // region aria-expanded

    @Test
    fun `should set aria-expanded attribute to true`() = runTest {
        // when
        val button = nodes.button {
            aria.expanded = true
            +"Menu"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-expanded="true">Menu</button>
        """.trimIndent()
    }

    @Test
    fun `should set aria-expanded attribute to false`() = runTest {
        // when
        val button = nodes.button {
            aria.expanded = false
            +"Menu"
        }

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button aria-expanded="false">Menu</button>
        """.trimIndent()
    }

    // endregion

    // region aria-selected

    @Test
    fun `should set aria-selected attribute to true`() = runTest {
        // when
        val li = nodes.li {
            role = "tab"
            aria.selected = true
            +"Active Tab"
        }

        // then
        li.toSemanticEvents().renderHtml() sameAsHtml """
            <li role="tab" aria-selected="true">
              Active Tab
            </li>
        """.trimIndent()
    }

    @Test
    fun `should set aria-selected attribute to false`() = runTest {
        // when
        val li = nodes.li {
            role = "tab"
            aria.selected = false
            +"Inactive Tab"
        }

        // then
        li.toSemanticEvents().renderHtml() sameAsHtml """
            <li role="tab" aria-selected="false">
              Inactive Tab
            </li>
        """.trimIndent()
    }

    // endregion

    // region clearing attributes with null

    @Test
    fun `should remove role when set to null`() = runTest {
        // given
        val div = nodes.div {
            role = "alert"
            +"content"
        }

        // when
        div.role = null

        // then
        div should {
            have(role == null)
        }
        div.toSemanticEvents().renderHtml() sameAsHtml """
            <div>
              content
            </div>
        """.trimIndent()
    }

    @Test
    fun `should remove aria-label when set to null`() = runTest {
        // given
        val button = nodes.button {
            aria.label = "Close"
        }

        // when
        button.aria.label = null

        // then
        button.toSemanticEvents().renderHtml() sameAsHtml """
            <button></button>
        """.trimIndent()
    }

    @Test
    fun `should remove aria-hidden when set to null`() = runTest {
        // given
        val span = nodes.span {
            aria.hidden = true
            +"content"
        }

        // when
        span.aria.hidden = null

        // then
        span should {
            have(aria.hidden == null)
        }
        span.toSemanticEvents().renderHtml() sameAsHtml """
            <span>content</span>
        """.trimIndent()
    }

    @Test
    fun `should remove arbitrary aria attribute when set to null`() = runTest {
        // given
        val div = nodes.div {
            aria["live"] = "polite"
            +"content"
        }

        // when
        div.aria["live"] = null

        // then
        div.toSemanticEvents().renderHtml() sameAsHtml """
            <div>
              content
            </div>
        """.trimIndent()
    }

    // endregion

    // region reading boolean aria attributes

    @Test
    fun `should read boolean aria attributes set to true or false`() {
        // given
        val button = nodes.button()
        button.setAttribute("aria-hidden", "true")
        button.setAttribute("aria-disabled", "false")
        button.setAttribute("aria-expanded", "true")
        button.setAttribute("aria-selected", "false")

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == true)
        assert(aria.disabled == false)
        assert(aria.expanded == true)
        assert(aria.selected == false)
    }

    @Test
    fun `should read boolean aria attributes with value undefined as null`() {
        // given
        val button = nodes.button()
        listOf("hidden", "disabled", "expanded", "selected").forEach {
            button.setAttribute("aria-$it", "undefined")
        }

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == null)
        assert(aria.disabled == null)
        assert(aria.expanded == null)
        assert(aria.selected == null)
    }

    @Test
    fun `should read boolean aria attributes with empty value as null`() {
        // given
        val button = nodes.button()
        listOf("hidden", "disabled", "expanded", "selected").forEach {
            button.setAttribute("aria-$it", "")
        }

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == null)
        assert(aria.disabled == null)
        assert(aria.expanded == null)
        assert(aria.selected == null)
    }

    @Test
    fun `should read boolean aria attributes ASCII case-insensitively`() {
        // given
        val button = nodes.button()
        button.setAttribute("aria-hidden", "TRUE")
        button.setAttribute("aria-disabled", "False")
        button.setAttribute("aria-expanded", "True")
        button.setAttribute("aria-selected", "fAlSe")

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == true)
        assert(aria.disabled == false)
        assert(aria.expanded == true)
        assert(aria.selected == false)
    }

    @Test
    fun `should read boolean aria attributes with non-ASCII case variant as null`() {
        // given
        val button = nodes.button()
        // LATIN SMALL LETTER LONG S, which Unicode case folding maps to s
        button.setAttribute("aria-hidden", "fal\u017Fe")
        // FULLWIDTH LATIN CAPITAL LETTERS
        button.setAttribute("aria-disabled", "\uFF34\uFF32\uFF35\uFF25")
        // LATIN SMALL LETTER U WITH DIAERESIS
        button.setAttribute("aria-expanded", "tr\u00FCe")
        // COMBINING DOT ABOVE after a plain ASCII token
        button.setAttribute("aria-selected", "true\u0307")

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == null)
        assert(aria.disabled == null)
        assert(aria.expanded == null)
        assert(aria.selected == null)
    }

    @Test
    fun `should read boolean aria attributes padded with whitespace as null`() {
        // given
        val button = nodes.button()
        button.setAttribute("aria-hidden", " true ")
        button.setAttribute("aria-disabled", "false ")
        button.setAttribute("aria-expanded", "\ttrue")
        button.setAttribute("aria-selected", "false\n")

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == null)
        assert(aria.disabled == null)
        assert(aria.expanded == null)
        assert(aria.selected == null)
    }

    @Test
    fun `should read boolean aria attributes with other value as null`() {
        // given
        val button = nodes.button()
        button.setAttribute("aria-hidden", "mixed")
        button.setAttribute("aria-disabled", "truee")
        button.setAttribute("aria-expanded", "yes")
        button.setAttribute("aria-selected", "1")

        // when
        val aria = button.aria

        // then
        assert(aria.hidden == null)
        assert(aria.disabled == null)
        assert(aria.expanded == null)
        assert(aria.selected == null)
    }

    // endregion

    // region generic aria attributes

    @Test
    fun `should set arbitrary aria attributes via indexed access`() = runTest {
        // when
        val div = nodes.div {
            aria["live"] = "assertive"
            aria["atomic"] = "true"
            +"Dynamic content"
        }

        // then
        div.toSemanticEvents().renderHtml() sameAsHtml """
            <div aria-live="assertive" aria-atomic="true">
              Dynamic content
            </div>
        """.trimIndent()
    }

    // endregion

    // region combined usage

    @Test
    fun `should combine role and multiple aria attributes`() = runTest {
        // when
        val nav = nodes.nav {
            role = "tablist"
            aria.label = "Main navigation"
            button {
                role = "tab"
                aria.selected = true
                aria.label = "Home"
                +"Home"
            }
            button {
                role = "tab"
                aria.selected = false
                aria.disabled = true
                aria.label = "Settings"
                +"Settings"
            }
        }

        // then
        nav.toSemanticEvents().renderHtml() sameAsHtml """
            <nav role="tablist" aria-label="Main navigation">
              <button role="tab" aria-selected="true" aria-label="Home">Home</button><button role="tab" aria-selected="false" aria-disabled="true" aria-label="Settings">Settings</button>
            </nav>
        """.trimIndent()
    }

    // endregion

}
