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
 * An HTML `<template>` element is built into its [HTMLTemplateElement.content],
 * which is also what gets cleared, like the `template { }` builder does,
 * while [NodeBuilder.node] stays the element itself,
 * so that properties and attributes set in the [block] still land on the `<template>`.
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

/** The value of `Node.ELEMENT_NODE`, inlined not to read the global `Node`. */
private const val ELEMENT_NODE: Short = 1

/** The value of `Node.DOCUMENT_NODE`, inlined not to read the global `Node`. */
private const val DOCUMENT_NODE: Short = 9

private const val HTML_NAMESPACE = "http://www.w3.org/1999/xhtml"

/**
 * The node receiving the children built for this node:
 * the [HTMLTemplateElement.content] of an HTML `<template>` element,
 * otherwise the node itself.
 *
 * The template is recognized by its namespace and local name, which the DOM maps
 * to `HTMLTemplateElement` in every document, instead of an `instanceof` check
 * failing for an element of another realm (e.g. of an iframe);
 * an SVG or MathML element named `template` has no `content`, and is not one.
 */
private val Node.contentOrSelf: Node
    get() {
        if (nodeType == ELEMENT_NODE) {
            val element = unsafeCast<Element>()
            if (element.localName == "template" && element.namespaceURI == HTML_NAMESPACE) {
                return element.unsafeCast<HTMLTemplateElement>().content
            }
        }
        return this
    }

/**
 * Removes all the children of this node,
 * or of its [HTMLTemplateElement.content] if it is an HTML `<template>` element.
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
    contentOrSelf.clear()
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
 *
 * An HTML `<template>` element gets them appended to its [HTMLTemplateElement.content],
 * while properties and attributes set in the [block] land on the element itself - see [invoke].
 */
public inline operator fun <T : Node> T.plus(
    crossinline block: NodeBuilder<T>.() -> Unit
): T {
    NodeBuilder(this).block()
    return this
}

/**
 * Builds the children of the [node].
 *
 * The children of an HTML `<template>` element are built
 * into its [HTMLTemplateElement.content],
 * while the [node] is still the element itself,
 * e.g. for setting its properties and [attributes].
 */
@DomDsl
public class NodeBuilder<T : Node>(
    public val node: T
) {

    /**
     * The parent of the nodes built by this builder: the [node],
     * or its [HTMLTemplateElement.content] if it is an HTML `<template>` element.
     */
    @PublishedApi
    internal val container: Node = node.contentOrSelf

    /**
     * Replaces the contents of the [node]: removes all of its children,
     * then builds new ones with the [block].
     *
     * A [Document] keeps its [DocumentType] child (`<!DOCTYPE html>`),
     * unless the [block] appends a doctype itself,
     * and an HTML `<template>` element gets its [HTMLTemplateElement.content]
     * replaced - see [Node.invoke].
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

    /**
     * Appends the nodes built with the [block] to the [node],
     * keeping its existing children - see [Node.plus].
     */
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
        val element = container.ownerOrSelfDocument.createElement(name).unsafeCast<E>()
        if (klass != null) {
            element.className = klass
        }
        if (id != null) {
            element.id = id
        }
        NodeBuilder(element).block()
        container.appendChild(element)
        return element
    }

    public fun <T : Element> elementNs(
        namespace: String,
        name: String,
        klass: String? = null,
        id: String? = null,
        block: NodeBuilder<T>.() -> Unit = {}
    ): T {

        val element = container.ownerOrSelfDocument.createElementNS(
            namespace, name
        ).unsafeCast<T>()

        if (klass != null) {
            element["class"] = klass
        }
        if (id != null) {
            element.id = id
        }

        NodeBuilder(element).block()
        container.appendChild(element)
        return element
    }

    @Suppress("NOTHING_TO_INLINE")
    public inline operator fun Node.unaryPlus() {
        container.appendChild(this)
    }

    /**
     * The last [Text] node created by this builder; consecutive strings are merged
     * into it, but never into a [Text] node owned by the caller.
     */
    private var lastText: Text? = null

    public operator fun String.unaryPlus() {
        val text = lastText
        if (text != null && text === container.lastChild) {
            text.appendData(this)
        } else {
            val created = container.ownerOrSelfDocument.createTextNode(this)
            container.appendChild(created)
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
