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

package com.xemantic.kotlin.js.collections

import com.xemantic.kotlin.js.dom.element.set
import com.xemantic.kotlin.js.dom.html.div
import com.xemantic.kotlin.js.dom.html.li
import com.xemantic.kotlin.js.dom.html.ul
import com.xemantic.kotlin.js.dom.nodes
import com.xemantic.kotlin.test.assert
import com.xemantic.kotlin.test.have
import com.xemantic.kotlin.test.should
import kotlinx.browser.document
import kotlin.test.Test

class ItemArrayLikesTest {

    @Test
    fun `should iterate over all items in ItemArrayLike`() {
        // given
        val element = nodes.div {
            node["id"] = "test"
            node["class"] = "foot"
            node["data-value"] = "bar"
        }

        // when
        val names = mutableListOf<String>()
        element.attributes.forEach { attr ->
            names.add(attr.name)
        }

        // then
        assert(names == listOf("id", "class", "data-value"))
    }

    @Test
    fun `should not invoke action for empty ItemArrayLike`() {
        // given
        val element = document.createElement("div")

        // when
        var count = 0
        element.attributes.forEach { count++ }

        // then
        assert(count == 0)
    }

    @Test
    fun `should iterate over child nodes`() {
        // given
        val parent = nodes.ul {
            li()
            li()
            li()
        }

        // when
        val tagNames = mutableListOf<String>()
        parent.childNodes.forEach { node ->
            tagNames.add(node.nodeName)
        }

        // then
        tagNames should {
            have(size == 3)
            have(all { it == "LI" })
        }
    }

    @Test
    fun `should iterate over single item`() {
        // given
        val element = nodes.div(id = "only")

        // when
        val values = mutableListOf<String>()
        element.attributes.forEach { attr ->
            values.add(attr.value)
        }

        // then
        assert(values.size == 1)
        assert(values[0] == "only")
    }

    @Test
    fun `should keep the smart cast of a variable reassigned after forEach in its action`() {
        // given
        val element = nodes.div {
            node["id"] = "test"
            node["data-value"] = "bar"
        }
        var prefix: String? = "attr-"

        // when
        var length = 0
        if (prefix != null) {
            element.attributes.forEach { attr ->
                length += prefix.length + attr.name.length
            }
        }
        prefix = element.getAttribute("missing")

        // then
        assert(prefix == null)
        assert(length == "attr-id".length + "attr-data-value".length)
    }

}
