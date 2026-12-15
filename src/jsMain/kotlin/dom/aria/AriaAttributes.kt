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

import com.xemantic.kotlin.js.dom.NodeBuilder
import com.xemantic.kotlin.js.dom.element.get
import com.xemantic.kotlin.js.dom.element.set
import org.w3c.dom.Element

public inline var Element.role: String?
    get() = this["role"]
    set(value) {
        if (value == null) {
            removeAttribute("role")
        } else {
            this["role"] = value
        }
    }

public inline var <T : Element> NodeBuilder<T>.role: String?
    get() = node.role
    set(value) { node.role = value }

public inline var AriaBuilder.label: String?
    get() = get("label")
    set(value) { set("label", value) }

/**
 * Maps an ARIA `true` / `false` attribute value to a [Boolean],
 * and anything else (absent, `undefined`, empty, or any other token) to `null`,
 * so that reading authored markup never throws.
 *
 * The token is compared ASCII case-insensitively, as browsers do,
 * so `TRUE` and `False` are recognized as well.
 * Only the letters `A`-`Z` are folded:
 * a character which merely case-folds to an ASCII letter in Unicode
 * (e.g. the long s in `fal\u017Fe`) does not match.
 * Surrounding whitespace is not trimmed, as browsers do not trim it either,
 * so ` true ` gives `null`.
 */
@PublishedApi
internal fun String?.toAriaBoolean(): Boolean? = when {
    this == null -> null
    equalsIgnoringAsciiCase("true") -> true
    equalsIgnoringAsciiCase("false") -> false
    else -> null
}

/**
 * Compares this string with the [token], which must be lowercase ASCII.
 *
 * `String.equals(other, ignoreCase = true)` is not used on purpose,
 * as it applies Unicode case mapping.
 */
private fun String.equalsIgnoringAsciiCase(token: String): Boolean {
    if (length != token.length) return false
    for (index in token.indices) {
        val char = this[index]
        val folded = if (char in 'A'..'Z') char + ('a' - 'A') else char
        if (folded != token[index]) return false
    }
    return true
}

public inline var AriaBuilder.hidden: Boolean?
    get() = get("hidden").toAriaBoolean()
    set(value) { set("hidden", value?.toString()) }

public inline var AriaBuilder.disabled: Boolean?
    get() = get("disabled").toAriaBoolean()
    set(value) { set("disabled", value?.toString()) }

public inline var AriaBuilder.expanded: Boolean?
    get() = get("expanded").toAriaBoolean()
    set(value) { set("expanded", value?.toString()) }

public inline var AriaBuilder.selected: Boolean?
    get() = get("selected").toAriaBoolean()
    set(value) { set("selected", value?.toString()) }
