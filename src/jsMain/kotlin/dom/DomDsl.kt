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

package com.xemantic.kotlin.js.dom

import com.xemantic.kotlin.js.dom.element.set
import kotlinx.browser.document
import kotlinx.dom.clear
import org.w3c.dom.*
import org.w3c.dom.css.CSSStyleDeclaration

@DslMarker
public annotation class DomDsl

public val nodes: NodeBuilder<DocumentFragment> get() = NodeBuilder(
    node = document.createDocumentFragment()
)

/**
 * Replaces the contents of this node: removes all of its children,
 * then builds new ones with the [block].
 *
 * A [Document] keeps its [DocumentType] child (`<!DOCTYPE html>`),
 * so that a rebuilt page does not fall back to quirks mode:
 * the doctype is detached together with the other children,
 * and put back as the first child once the [block] is done (also when it throws).
 * A doctype appended by the [block] itself (`+doctype`, before the root element,
 * as the DOM requires) takes the place of the kept one -
 * be it the same node or another one.
 *
 * Use [plus] to append without removing anything.
 */
public inline operator fun <T : Node> T.invoke(
    crossinline block: NodeBuilder<T>.() -> Unit
): T {
    val doctype = clearContents()
    try {
        NodeBuilder(this).block()
    } finally {
        restoreDoctype(doctype)
    }
    return this
}

/** The value of `Node.DOCUMENT_NODE`, inlined not to read the global `Node`. */
private const val DOCUMENT_NODE: Short = 9

/**
 * Removes all the children of this node.
 *
 * @return the removed [DocumentType] if this node is a [Document] having one,
 *   to be passed to [restoreDoctype].
 */
@PublishedApi
internal fun Node.clearContents(): DocumentType? {
    val doctype = if (nodeType == DOCUMENT_NODE) {
        unsafeCast<Document>().doctype
    } else {
        null
    }
    clear()
    return doctype
}

/**
 * Puts the [doctype] removed by [clearContents] back as the first child of this [Document],
 * unless the document got a doctype in the meantime, or the [doctype] was adopted elsewhere.
 */
@PublishedApi
internal fun Node.restoreDoctype(doctype: DocumentType?) {
    if (doctype != null
        && doctype.parentNode == null
        && unsafeCast<Document>().doctype == null
    ) {
        // always valid: no other doctype, and no element can precede the first child
        insertBefore(doctype, firstChild)
    }
}

/**
 * Appends the nodes built with the [block] to this node,
 * keeping its existing children.
 */
public inline operator fun <T : Node> T.plus(
    crossinline block: NodeBuilder<T>.() -> Unit
): T {
    NodeBuilder(this).block()
    return this
}

@DomDsl
public class NodeBuilder<T : Node>(
    public val node: T
) {

    /**
     * Replaces the contents of the [node]: removes all of its children,
     * then builds new ones with the [block].
     *
     * A [Document] keeps its [DocumentType] child (`<!DOCTYPE html>`),
     * unless the [block] appends a doctype itself - see [Node.invoke].
     */
    public inline operator fun invoke(
        crossinline block: NodeBuilder<T>.() -> Unit
    ) {
        val doctype = node.clearContents()
        try {
            block()
        } finally {
            node.restoreDoctype(doctype)
        }
    }

    public inline operator fun plus(
        crossinline block: NodeBuilder<T>.() -> Unit
    ) {
        block()
    }

    public operator fun String.invoke(
        klass: String? = null,
        id: String? = null,
        block: NodeBuilder<Element>.() -> Unit = {}
    ): Element = element(name = this, klass, id, block)

    public fun <E : Element> element(
        name: String,
        klass: String? = null,
        id: String? = null,
        block: NodeBuilder<E>.() -> Unit = {}
    ): E {
        val element = node.ownerOrSelfDocument.createElement(name).unsafeCast<E>()
        if (klass != null) {
            element.className = klass
        }
        if (id != null) {
            element.id = id
        }
        NodeBuilder(element).block()
        node.appendChild(element)
        return element
    }

    public fun <T : Element> elementNs(
        namespace: String,
        name: String,
        klass: String? = null,
        id: String? = null,
        block: NodeBuilder<T>.() -> Unit = {}
    ): T {

        val element = node.ownerOrSelfDocument.createElementNS(
            namespace, name
        ).unsafeCast<T>()

        if (klass != null) {
            element["class"] = klass
        }
        if (id != null) {
            element.id = id
        }

        NodeBuilder(element).block()
        node.appendChild(element)
        return element
    }

    @Suppress("NOTHING_TO_INLINE")
    public inline operator fun Node.unaryPlus() {
        node.appendChild(this)
    }

    /**
     * The last [Text] node created by this builder; consecutive strings are merged
     * into it, but never into a [Text] node owned by the caller.
     */
    private var lastText: Text? = null

    public operator fun String.unaryPlus() {
        val text = lastText
        if (text != null && text === node.lastChild) {
            text.appendData(this)
        } else {
            val created = node.ownerOrSelfDocument.createTextNode(this)
            node.appendChild(created)
            lastText = created
        }
    }

    public inline fun attributes(
        crossinline block: T.() -> Unit
    ) {
        node.block()
    }

}

/**
 * The [Document] creating nodes for this [Node]: its owner document,
 * or the node itself when it is a [Document], whose `ownerDocument` is `null`.
 */
private val Node.ownerOrSelfDocument: Document
    get() = ownerDocument ?: unsafeCast<Document>()

public inline val <T: HTMLElement> NodeBuilder<T>.dataset: DataBuilder get() = DataBuilder(
    element = node
)

public class DataBuilder(
    @PublishedApi
    internal val element: HTMLElement
) {

    @Suppress("NOTHING_TO_INLINE")
    public inline operator fun get(
        name: String
    ): String? = element.dataset[name]

    @Suppress("NOTHING_TO_INLINE")
    public inline operator fun set(
        name: String,
        value: String?
    ) {
        if (value != null) {
            element.dataset[name] = value
        } else {
            @Suppress("UnusedVariable", "unused")
            val dataset = element.dataset
            js("delete dataset[name]")
        }
    }

}

public inline var <T : HTMLElement> NodeBuilder<T>.hidden: Boolean
    get() = node.hidden
    set(value) { node.hidden = value }

public inline val <T : HTMLElement> NodeBuilder<T>.style: CSSStyleDeclaration get() = node.style
