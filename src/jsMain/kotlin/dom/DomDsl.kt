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
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

@DslMarker
public annotation class DomDsl

public val nodes: NodeBuilder<DocumentFragment> get() = NodeBuilder(
    node = document.createDocumentFragment()
)

/**
 * Replaces the contents of this node: removes all of its children,
 * then builds new ones with the [block].
 *
 * The children of an HTML `<template>` element are not what it instantiates:
 * build into its [HTMLTemplateElement.content] instead (`template.content { … }`),
 * like the `template { }` builder does.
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
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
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
 *
 * To append to what an HTML `<template>` element instantiates,
 * use its [HTMLTemplateElement.content] (`template.content + { … }`) - see [invoke].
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
 * A value class: the builder is the [node] itself at runtime, with nothing allocated for it,
 * as long as it is not passed around as a value (e.g. stored, or given to a function type).
 * It therefore cannot hold any state of its own.
 */
@DomDsl
public value class NodeBuilder<T : Node>(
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
        contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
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

    public inline operator fun String.invoke(
        klass: String? = null,
        id: String? = null,
        crossinline block: NodeBuilder<Element>.() -> Unit = {}
    ): Element {
        contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
        return element(name = this, klass, id, block)
    }

    public inline fun <E : Element> element(
        name: String,
        klass: String? = null,
        id: String? = null,
        crossinline block: NodeBuilder<E>.() -> Unit = {}
    ): E {
        contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
        return node.appendElement(name, klass, id) {
            NodeBuilder(it).block()
        }
    }

    public inline fun <T : Element> elementNs(
        namespace: String,
        name: String,
        klass: String? = null,
        id: String? = null,
        crossinline block: NodeBuilder<T>.() -> Unit = {}
    ): T {
        contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
        return node.appendElementNs(namespace, name, klass, id) {
            NodeBuilder(it).block()
        }
    }

    @Suppress("NOTHING_TO_INLINE")
    public inline operator fun Node.unaryPlus() {
        node.appendChild(this)
    }

    /**
     * Appends this string as a new [Text] node.
     *
     * Every string gets a node of its own: consecutive strings are not merged,
     * as the builder cannot tell a [Text] node it created from one owned by the caller.
     */
    public operator fun String.unaryPlus() {
        // ParentNode.append creates the Text node in the document of the node
        node.asDynamic().append(this)
    }

    public inline fun attributes(
        crossinline block: T.() -> Unit
    ) {
        contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
        node.block()
    }

}

/**
 * The [Document] creating nodes for this [Node]: its owner document,
 * or the node itself when it is a [Document], whose `ownerDocument` is `null`.
 */
private val Node.ownerOrSelfDocument: Document
    get() = ownerDocument ?: unsafeCast<Document>()

/** The namespace of HTML elements. */
private const val HTML_NAMESPACE = "http://www.w3.org/1999/xhtml"

/**
 * Whether this document is the inert one owning the contents of `<template>` elements
 * ([HTMLTemplateElement.content]), and not a document of its own.
 *
 * Such a document cannot be told from any other one directly,
 * but it is the only kind owning the content of a template created in it:
 * the content of a template of a regular document belongs to another, inert document.
 */
private val Document.isTemplateContentsOwner: Boolean
    get() = createElementNS(
        HTML_NAMESPACE, "template"
    ).unsafeCast<HTMLTemplateElement>().content.ownerDocument === this

/**
 * Creates the `name` element, runs the [block] on it, then appends it to this node.
 *
 * The element is created with `createElement` of the document owning this node,
 * so it is an HTML element in an HTML or XHTML document, and an element in no namespace
 * in any other XML document.
 * The one exception is the content of a `<template>` outside an HTML document:
 * the inert document owning it is a plain XML document even when the template lives in an XHTML one,
 * and yet the element is created in the HTML namespace there,
 * as only an HTML element has such content.
 * It is the element `createElement` of an XHTML document creates - the whole `name` is its local name,
 * also with a colon in it (`createElementNS` would split the prefix off, or throw) -
 * and such a document is what creates it: a new, empty one for every element, as there is nowhere to keep it.
 * The element is adopted by the document of the content before the [block] runs.
 *
 * Limits:
 * - the inert document of an XHTML document cannot be told from the one of any other XML document,
 *   so the content of an HTML `<template>` put into a plain XML document is built out of HTML elements as well,
 * - only the elements built here are corrected: a `Document.createElement` called directly
 *   on the document of the content still yields an element in no namespace,
 * - a custom element is not upgraded (its constructor does not run) on creation,
 *   like anything else in template content.
 *
 * All the creation logic lives here, out of the inline element builders,
 * which only wrap the bare element into a [NodeBuilder] at the call site.
 */
@PublishedApi
internal fun <E : Element> Node.appendElement(
    name: String,
    klass: String?,
    id: String?,
    block: (E) -> Unit
): E {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    val document = ownerOrSelfDocument
    var created = document.createElement(name)
    // never the case in an HTML or XHTML document, so they pay only for this check
    if (created.namespaceURI == null && document.isTemplateContentsOwner) {
        created = document.adoptNode(
            document.implementation.createDocument(
                HTML_NAMESPACE, "", null
            ).createElement(name)
        ).unsafeCast<Element>()
    }
    val element = created.unsafeCast<E>()
    if (klass != null) {
        element.className = klass
    }
    if (id != null) {
        element.id = id
    }
    block(element)
    appendChild(element)
    return element
}

/** The [appendElement] of an element in the [namespace]. */
@PublishedApi
internal fun <E : Element> Node.appendElementNs(
    namespace: String,
    name: String,
    klass: String?,
    id: String?,
    block: (E) -> Unit
): E {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    val element = ownerOrSelfDocument.createElementNS(
        namespace, name
    ).unsafeCast<E>()
    if (klass != null) {
        element["class"] = klass
    }
    if (id != null) {
        element.id = id
    }
    block(element)
    appendChild(element)
    return element
}

public inline val <T: HTMLElement> NodeBuilder<T>.dataset: DataBuilder get() = DataBuilder(
    element = node
)

public value class DataBuilder(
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
            @Suppress("UNUSED_VARIABLE", "unused")
            val dataset = element.dataset
            js("delete dataset[name]")
        }
    }

}

public inline var <T : HTMLElement> NodeBuilder<T>.hidden: Boolean
    get() = node.hidden
    set(value) { node.hidden = value }

public inline val <T : HTMLElement> NodeBuilder<T>.style: CSSStyleDeclaration get() = node.style
