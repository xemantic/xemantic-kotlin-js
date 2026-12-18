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
import com.xemantic.kotlin.js.dom.appendElement
import com.xemantic.kotlin.js.dom.aria.aria
import com.xemantic.kotlin.js.dom.aria.hidden
import org.w3c.dom.*
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

// region Document structure

public inline fun NodeBuilder<*>.html(
    klass: String? = null,
    lang: String? = null,
    crossinline block: NodeBuilder<HTMLHtmlElement>.() -> Unit = {}
): HTMLHtmlElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("html", klass) {
        if (lang != null) { node.lang = lang }
        block()
    }
}

public inline fun NodeBuilder<*>.head(
    crossinline block: NodeBuilder<HTMLHeadElement>.() -> Unit = {}
): HTMLHeadElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("head") { block() }
}

public inline fun NodeBuilder<*>.body(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLBodyElement>.() -> Unit = {}
): HTMLBodyElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("body", klass) { block() }
}

public inline fun NodeBuilder<*>.title(
    crossinline block: NodeBuilder<HTMLTitleElement>.() -> Unit = {}
): HTMLTitleElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("title") { block() }
}

// endregion

// region Metadata and scripting

public inline fun NodeBuilder<*>.base(
    href: String? = null,
    target: String? = null,
    crossinline block: NodeBuilder<HTMLBaseElement>.() -> Unit = {}
): HTMLBaseElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("base") {
        if (href != null) { node.href = href }
        if (target != null) { node.target = target }
        block()
    }
}

public inline fun NodeBuilder<*>.link(
    href: String? = null,
    rel: String? = null,
    crossinline block: NodeBuilder<HTMLLinkElement>.() -> Unit = {}
): HTMLLinkElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("link") {
        if (href != null) { node.href = href }
        if (rel != null) { node.rel = rel }
        block()
    }
}

public inline fun NodeBuilder<*>.meta(
    name: String? = null,
    content: String? = null,
    crossinline block: NodeBuilder<HTMLMetaElement>.() -> Unit = {}
): HTMLMetaElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("meta") {
        if (name != null) { node.name = name }
        if (content != null) { node.content = content }
        block()
    }
}

public inline fun NodeBuilder<*>.style(
    crossinline block: NodeBuilder<HTMLStyleElement>.() -> Unit = {}
): HTMLStyleElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("style") { block() }
}

public inline fun NodeBuilder<*>.script(
    src: String? = null,
    crossinline block: NodeBuilder<HTMLScriptElement>.() -> Unit = {}
): HTMLScriptElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("script") {
        if (src != null) { node.src = src }
        block()
    }
}

public inline fun NodeBuilder<*>.noscript(
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("noscript") { block() }
}

// endregion

// region Sections

public inline fun NodeBuilder<*>.header(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("header", klass, id) { block() }
}

public inline fun NodeBuilder<*>.footer(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("footer", klass, id) { block() }
}

public inline fun NodeBuilder<*>.main(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("main", klass, id) { block() }
}

public inline fun NodeBuilder<*>.nav(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("nav", klass, id) { block() }
}

public inline fun NodeBuilder<*>.section(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("section", klass, id) { block() }
}

public inline fun NodeBuilder<*>.article(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("article", klass, id) { block() }
}

public inline fun NodeBuilder<*>.aside(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("aside", klass, id) { block() }
}

public inline fun NodeBuilder<*>.address(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("address", klass, id) { block() }
}

public inline fun NodeBuilder<*>.hgroup(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("hgroup", klass, id) { block() }
}

public inline fun NodeBuilder<*>.search(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("search", klass, id) { block() }
}

// endregion

// region Headings

public inline fun NodeBuilder<*>.h1(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h1", klass, id) { block() }
}

public inline fun NodeBuilder<*>.h2(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h2", klass, id) { block() }
}

public inline fun NodeBuilder<*>.h3(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h3", klass, id) { block() }
}

public inline fun NodeBuilder<*>.h4(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h4", klass, id) { block() }
}

public inline fun NodeBuilder<*>.h5(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h5", klass, id) { block() }
}

public inline fun NodeBuilder<*>.h6(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("h6", klass, id) { block() }
}

// endregion

// region Grouping content

public inline fun NodeBuilder<*>.div(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLDivElement>.() -> Unit = {}
): HTMLDivElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("div", klass, id) { block() }
}

public inline fun NodeBuilder<*>.p(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLParagraphElement>.() -> Unit = {}
): HTMLParagraphElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("p", klass) { block() }
}

public inline fun NodeBuilder<*>.pre(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLPreElement>.() -> Unit = {}
): HTMLPreElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("pre", klass) { block() }
}

public inline fun NodeBuilder<*>.blockquote(
    klass: String? = null,
    cite: String? = null,
    crossinline block: NodeBuilder<HTMLQuoteElement>.() -> Unit = {}
): HTMLQuoteElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("blockquote", klass) {
        if (cite != null) { node.cite = cite }
        block()
    }
}

public inline fun NodeBuilder<*>.figure(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("figure", klass) { block() }
}

public inline fun NodeBuilder<*>.figcaption(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("figcaption", klass) { block() }
}

public inline fun NodeBuilder<*>.hr(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLHRElement>.() -> Unit = {}
): HTMLHRElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("hr", klass) { block() }
}

// endregion

// region Lists

public inline fun NodeBuilder<*>.ul(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLUListElement>.() -> Unit = {}
): HTMLUListElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("ul", klass) { block() }
}

public inline fun NodeBuilder<*>.ol(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLOListElement>.() -> Unit = {}
): HTMLOListElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("ol", klass) { block() }
}

public inline fun NodeBuilder<*>.li(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLLIElement>.() -> Unit = {}
): HTMLLIElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("li", klass) { block() }
}

public inline fun NodeBuilder<*>.dl(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("dl", klass) { block() }
}

public inline fun NodeBuilder<*>.dt(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("dt", klass) { block() }
}

public inline fun NodeBuilder<*>.dd(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("dd", klass) { block() }
}

public inline fun NodeBuilder<*>.menu(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("menu", klass) { block() }
}

// endregion

// region Tables

public inline fun NodeBuilder<*>.table(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLTableElement>.() -> Unit = {}
): HTMLTableElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("table", klass, id) { block() }
}

public inline fun NodeBuilder<*>.caption(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableCaptionElement>.() -> Unit = {}
): HTMLTableCaptionElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("caption", klass) { block() }
}

public inline fun NodeBuilder<*>.thead(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("thead", klass) { block() }
}

public inline fun NodeBuilder<*>.tbody(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("tbody", klass) { block() }
}

public inline fun NodeBuilder<*>.tfoot(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("tfoot", klass) { block() }
}

public inline fun NodeBuilder<*>.tr(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableRowElement>.() -> Unit = {}
): HTMLTableRowElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("tr", klass) { block() }
}

public inline fun NodeBuilder<*>.th(
    klass: String? = null,
    scope: String? = null,
    crossinline block: NodeBuilder<HTMLTableCellElement>.() -> Unit = {}
): HTMLTableCellElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("th", klass) {
        if (scope != null) { node.scope = scope }
        block()
    }
}

public inline fun NodeBuilder<*>.td(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableCellElement>.() -> Unit = {}
): HTMLTableCellElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("td", klass) { block() }
}

public inline fun NodeBuilder<*>.colgroup(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLTableColElement>.() -> Unit = {}
): HTMLTableColElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("colgroup", klass) { block() }
}

public inline fun NodeBuilder<*>.col(
    klass: String? = null,
    span: Int? = null,
    crossinline block: NodeBuilder<HTMLTableColElement>.() -> Unit = {}
): HTMLTableColElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("col", klass) {
        if (span != null) { node.span = span }
        block()
    }
}

// endregion

// region Text-level semantics

public inline fun NodeBuilder<*>.span(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLSpanElement>.() -> Unit = {}
): HTMLSpanElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("span", klass) { block() }
}

public inline fun NodeBuilder<*>.a(
    klass: String? = null,
    href: String? = null,
    target: String? = null,
    crossinline block: NodeBuilder<HTMLAnchorElement>.() -> Unit = {}
): HTMLAnchorElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("a", klass) {
        if (href != null) { node.href = href }
        if (target != null) { node.target = target }
        block()
    }
}

public inline fun NodeBuilder<*>.strong(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("strong", klass) { block() }
}

public inline fun NodeBuilder<*>.em(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("em", klass) { block() }
}

public inline fun NodeBuilder<*>.b(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("b", klass) { block() }
}

public inline fun NodeBuilder<*>.i(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("i", klass) { block() }
}

public inline fun NodeBuilder<*>.u(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("u", klass) { block() }
}

public inline fun NodeBuilder<*>.s(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("s", klass) { block() }
}

public inline fun NodeBuilder<*>.small(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("small", klass) { block() }
}

public inline fun NodeBuilder<*>.mark(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("mark", klass) { block() }
}

public inline fun NodeBuilder<*>.sub(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("sub", klass) { block() }
}

public inline fun NodeBuilder<*>.sup(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("sup", klass) { block() }
}

public inline fun NodeBuilder<*>.abbr(
    klass: String? = null,
    title: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("abbr", klass) {
        if (title != null) { node.title = title }
        block()
    }
}

public inline fun NodeBuilder<*>.cite(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("cite", klass) { block() }
}

public inline fun NodeBuilder<*>.code(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("code", klass) { block() }
}

public inline fun NodeBuilder<*>.dfn(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("dfn", klass) { block() }
}

public inline fun NodeBuilder<*>.kbd(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("kbd", klass) { block() }
}

public inline fun NodeBuilder<*>.samp(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("samp", klass) { block() }
}

public inline fun NodeBuilder<*>.`var`(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("var", klass) { block() }
}

public inline fun NodeBuilder<*>.q(
    klass: String? = null,
    cite: String? = null,
    crossinline block: NodeBuilder<HTMLQuoteElement>.() -> Unit = {}
): HTMLQuoteElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("q", klass) {
        if (cite != null) { node.cite = cite }
        block()
    }
}

public inline fun NodeBuilder<*>.time(
    klass: String? = null,
    dateTime: String? = null,
    crossinline block: NodeBuilder<HTMLTimeElement>.() -> Unit = {}
): HTMLTimeElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("time", klass) {
        if (dateTime != null) { node.dateTime = dateTime }
        block()
    }
}

public inline fun NodeBuilder<*>.data(
    klass: String? = null,
    value: String? = null,
    crossinline block: NodeBuilder<HTMLDataElement>.() -> Unit = {}
): HTMLDataElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("data", klass) {
        if (value != null) { node.value = value }
        block()
    }
}

public inline fun NodeBuilder<*>.ins(
    klass: String? = null,
    cite: String? = null,
    dateTime: String? = null,
    crossinline block: NodeBuilder<HTMLModElement>.() -> Unit = {}
): HTMLModElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("ins", klass) {
        if (cite != null) { node.cite = cite }
        if (dateTime != null) { node.dateTime = dateTime }
        block()
    }
}

public inline fun NodeBuilder<*>.del(
    klass: String? = null,
    cite: String? = null,
    dateTime: String? = null,
    crossinline block: NodeBuilder<HTMLModElement>.() -> Unit = {}
): HTMLModElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("del", klass) {
        if (cite != null) { node.cite = cite }
        if (dateTime != null) { node.dateTime = dateTime }
        block()
    }
}

public inline fun NodeBuilder<*>.ruby(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("ruby", klass) { block() }
}

public inline fun NodeBuilder<*>.rt(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("rt", klass) { block() }
}

public inline fun NodeBuilder<*>.rp(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("rp", klass) { block() }
}

public inline fun NodeBuilder<*>.bdi(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("bdi", klass) { block() }
}

public inline fun NodeBuilder<*>.bdo(
    klass: String? = null,
    dir: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("bdo", klass) {
        if (dir != null) { node.dir = dir }
        block()
    }
}

public inline fun NodeBuilder<*>.br(
    crossinline block: NodeBuilder<HTMLBRElement>.() -> Unit = {}
): HTMLBRElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("br") { block() }
}

public inline fun NodeBuilder<*>.wbr(
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("wbr") { block() }
}

// endregion

// region Forms

public inline fun NodeBuilder<*>.form(
    klass: String? = null,
    id: String? = null,
    action: String? = null,
    method: String? = null,
    crossinline block: NodeBuilder<HTMLFormElement>.() -> Unit = {}
): HTMLFormElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("form", klass, id) {
        if (action != null) { node.action = action }
        if (method != null) { node.method = method }
        block()
    }
}

public inline fun NodeBuilder<*>.fieldset(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLFieldSetElement>.() -> Unit = {}
): HTMLFieldSetElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("fieldset", klass) { block() }
}

public inline fun NodeBuilder<*>.legend(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLLegendElement>.() -> Unit = {}
): HTMLLegendElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("legend", klass) { block() }
}

public inline fun NodeBuilder<*>.label(
    klass: String? = null,
    htmlFor: String? = null,
    crossinline block: NodeBuilder<HTMLLabelElement>.() -> Unit = {}
): HTMLLabelElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("label", klass) {
        if (htmlFor != null) { node.htmlFor = htmlFor }
        block()
    }
}

public inline fun NodeBuilder<*>.input(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    type: String? = null,
    placeholder: String? = null,
    value: String? = null,
    crossinline block: NodeBuilder<HTMLInputElement>.() -> Unit = {}
): HTMLInputElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("input", klass, id) {
        if (name != null) { node.name = name }
        if (type != null) { node.type = type }
        if (placeholder != null) { node.placeholder = placeholder }
        if (value != null) { node.value = value }
        block()
    }
}

public inline fun NodeBuilder<*>.button(
    klass: String? = null,
    id: String? = null,
    type: String? = null,
    crossinline block: NodeBuilder<HTMLButtonElement>.() -> Unit = {}
): HTMLButtonElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("button", klass, id) {
        if (type != null) { node.type = type }
        block()
    }
}

public inline fun NodeBuilder<*>.select(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    crossinline block: NodeBuilder<HTMLSelectElement>.() -> Unit = {}
): HTMLSelectElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("select", klass, id) {
        if (name != null) { node.name = name }
        block()
    }
}

public inline fun NodeBuilder<*>.option(
    klass: String? = null,
    value: String? = null,
    crossinline block: NodeBuilder<HTMLOptionElement>.() -> Unit = {}
): HTMLOptionElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("option", klass) {
        if (value != null) { node.value = value }
        block()
    }
}

public inline fun NodeBuilder<*>.optgroup(
    klass: String? = null,
    label: String? = null,
    crossinline block: NodeBuilder<HTMLOptGroupElement>.() -> Unit = {}
): HTMLOptGroupElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("optgroup", klass) {
        if (label != null) { node.label = label }
        block()
    }
}

public inline fun NodeBuilder<*>.textarea(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    placeholder: String? = null,
    crossinline block: NodeBuilder<HTMLTextAreaElement>.() -> Unit = {}
): HTMLTextAreaElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("textarea", klass, id) {
        if (name != null) { node.name = name }
        if (placeholder != null) { node.placeholder = placeholder }
        block()
    }
}

public inline fun NodeBuilder<*>.output(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    crossinline block: NodeBuilder<HTMLOutputElement>.() -> Unit = {}
): HTMLOutputElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("output", klass, id) {
        if (name != null) { node.name = name }
        block()
    }
}

public inline fun NodeBuilder<*>.datalist(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLDataListElement>.() -> Unit = {}
): HTMLDataListElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("datalist", klass, id) { block() }
}

public inline fun NodeBuilder<*>.meter(
    klass: String? = null,
    value: Double? = null,
    min: Double? = null,
    max: Double? = null,
    crossinline block: NodeBuilder<HTMLMeterElement>.() -> Unit = {}
): HTMLMeterElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("meter", klass) {
        if (value != null) { node.value = value }
        if (min != null) { node.min = min }
        if (max != null) { node.max = max }
        block()
    }
}

public inline fun NodeBuilder<*>.progress(
    klass: String? = null,
    value: Double? = null,
    max: Double? = null,
    crossinline block: NodeBuilder<HTMLProgressElement>.() -> Unit = {}
): HTMLProgressElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("progress", klass) {
        if (value != null) { node.value = value }
        if (max != null) { node.max = max }
        block()
    }
}

// endregion

// region Embedded content

public inline fun NodeBuilder<*>.img(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    alt: String? = null,
    crossinline block: NodeBuilder<HTMLImageElement>.() -> Unit = {}
): HTMLImageElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("img", klass, id) {
        if (src != null) { node.src = src }
        if (alt != null) { node.alt = alt }
        block()
    }
}

public inline fun NodeBuilder<*>.picture(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLPictureElement>.() -> Unit = {}
): HTMLPictureElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("picture", klass) { block() }
}

public inline fun NodeBuilder<*>.source(
    src: String? = null,
    type: String? = null,
    srcset: String? = null,
    media: String? = null,
    crossinline block: NodeBuilder<HTMLSourceElement>.() -> Unit = {}
): HTMLSourceElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("source") {
        if (src != null) { node.src = src }
        if (type != null) { node.type = type }
        if (srcset != null) { node.srcset = srcset }
        if (media != null) { node.media = media }
        block()
    }
}

public inline fun NodeBuilder<*>.iframe(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    crossinline block: NodeBuilder<HTMLIFrameElement>.() -> Unit = {}
): HTMLIFrameElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("iframe", klass, id) {
        if (src != null) { node.src = src }
        block()
    }
}

public inline fun NodeBuilder<*>.embed(
    klass: String? = null,
    src: String? = null,
    type: String? = null,
    crossinline block: NodeBuilder<HTMLEmbedElement>.() -> Unit = {}
): HTMLEmbedElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("embed", klass) {
        if (src != null) { node.src = src }
        if (type != null) { node.type = type }
        block()
    }
}

public inline fun NodeBuilder<*>.`object`(
    klass: String? = null,
    data: String? = null,
    type: String? = null,
    crossinline block: NodeBuilder<HTMLObjectElement>.() -> Unit = {}
): HTMLObjectElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("object", klass) {
        if (data != null) { node.data = data }
        if (type != null) { node.type = type }
        block()
    }
}

public inline fun NodeBuilder<*>.video(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    crossinline block: NodeBuilder<HTMLVideoElement>.() -> Unit = {}
): HTMLVideoElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("video", klass, id) {
        if (src != null) { node.src = src }
        block()
    }
}

public inline fun NodeBuilder<*>.audio(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    crossinline block: NodeBuilder<HTMLAudioElement>.() -> Unit = {}
): HTMLAudioElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("audio", klass, id) {
        if (src != null) { node.src = src }
        block()
    }
}

public inline fun NodeBuilder<*>.track(
    src: String? = null,
    kind: String? = null,
    srclang: String? = null,
    label: String? = null,
    crossinline block: NodeBuilder<HTMLTrackElement>.() -> Unit = {}
): HTMLTrackElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("track") {
        if (src != null) { node.src = src }
        if (kind != null) { node.kind = kind }
        if (srclang != null) { node.srclang = srclang }
        if (label != null) { node.label = label }
        block()
    }
}

public inline fun NodeBuilder<*>.canvas(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLCanvasElement>.() -> Unit = {}
): HTMLCanvasElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("canvas", klass, id) { block() }
}

public inline fun NodeBuilder<*>.map(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    crossinline block: NodeBuilder<HTMLMapElement>.() -> Unit = {}
): HTMLMapElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("map", klass, id) {
        if (name != null) { node.name = name }
        block()
    }
}

public inline fun NodeBuilder<*>.area(
    crossinline block: NodeBuilder<HTMLAreaElement>.() -> Unit = {}
): HTMLAreaElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("area") { block() }
}

// endregion

// region Interactive

public inline fun NodeBuilder<*>.details(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLDetailsElement>.() -> Unit = {}
): HTMLDetailsElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("details", klass, id) { block() }
}

public inline fun NodeBuilder<*>.summary(
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("summary", klass) { block() }
}

public inline fun NodeBuilder<*>.dialog(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<HTMLDialogElement>.() -> Unit = {}
): HTMLDialogElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("dialog", klass, id) { block() }
}

// endregion

// region Template and slots

/**
 * Creates a `<template>` element.
 *
 * The [block] builds into [HTMLTemplateElement.content], not into the element itself,
 * so that cloning the content yields the built nodes.
 * The `<template>` element is therefore out of reach inside the [block]:
 * its [id] and [klass] are parameters, and anything else is set on the returned element,
 * for example with `plus`:
 *
 * ```
 * template(id = "row-template") {
 *     tr { td("name") } // built into the content
 * } + {
 *     dataset["kind"] = "row" // set on the <template> element
 * }
 * ```
 *
 * To build into an existing template, go through its content as well:
 * `template.content { … }` or `template.content + { … }`.
 *
 * In an XHTML document (`application/xhtml+xml`) the content is built out of HTML elements as well,
 * although the inert document owning it is a plain XML one there, creating elements in no namespace.
 * The [block] builds into a temporary fragment of an HTML-aware document then,
 * moved into the content once the block is done, which has two consequences:
 * - inside the [block] the `node` is that fragment, not the content, and it is empty afterwards,
 *   so do not keep it - take the [HTMLTemplateElement.content] of the returned element instead,
 * - the built nodes belong to the document of the content only after the block.
 *
 * Only this builder does so: `template.content { … }` and `template.content + { … }`
 * on an existing template build elements in no namespace in an XHTML document.
 * In a document which is neither HTML nor XHTML there is no HTML `<template>` to build into,
 * and this builder fails.
 *
 * Note: unlike in the other element builders, the first positional parameter is the [id],
 * not the [klass], as an id is what a template is usually looked up by.
 *
 * @param id the id of the `<template>` element.
 * @param klass the class of the `<template>` element.
 * @param block builds the [HTMLTemplateElement.content].
 */
public inline fun NodeBuilder<*>.template(
    id: String? = null,
    klass: String? = null,
    crossinline block: NodeBuilder<DocumentFragment>.() -> Unit = {}
): HTMLTemplateElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return node.appendTemplate(klass, id) {
        NodeBuilder(it).block()
    }
}

/**
 * Appends a `<template>` element, with its [HTMLTemplateElement.content] built by the [block].
 *
 * The nodes of the content are created by the document owning it, an inert one.
 * When that document creates HTML elements (the template is in an HTML document),
 * the [block] gets the content itself.
 * Otherwise (an XHTML document: its inert document is a plain XML one,
 * creating elements in no namespace) the [block] gets a fragment of a new, empty XHTML document,
 * which is appended to the content afterwards: the content adopts the built nodes.
 * A template nested in such a fragment is built the same way, by this function again.
 *
 * It is checked here, once per template, and not for every element built.
 */
@PublishedApi
internal fun Node.appendTemplate(
    klass: String?,
    id: String?,
    block: (DocumentFragment) -> Unit
): HTMLTemplateElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return appendElement("template", klass, id) { template ->
        val content = template.content
        val inert = content.ownerDocument.unsafeCast<Document>()
        if (inert.createElement("a").namespaceURI != null) {
            block(content)
        } else {
            val fragment = inert.implementation.createDocument(
                "http://www.w3.org/1999/xhtml", "", null
            ).createDocumentFragment()
            block(fragment)
            content.appendChild(fragment)
        }
    }
}

public inline fun NodeBuilder<*>.slot(
    klass: String? = null,
    name: String? = null,
    crossinline block: NodeBuilder<HTMLSlotElement>.() -> Unit = {}
): HTMLSlotElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return element("slot", klass) {
        if (name != null) { node.name = name }
        block()
    }
}

// endregion

// region Helpers

public inline fun NodeBuilder<*>.icon(
    name: String,
    klass: String? = null,
    crossinline block: NodeBuilder<HTMLElement>.() -> Unit = {}
) : HTMLElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return i(klass) {
        aria.hidden = true
        +name
        block()
    }
}

// endregion
