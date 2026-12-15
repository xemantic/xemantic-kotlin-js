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
import com.xemantic.kotlin.js.dom.aria.aria
import com.xemantic.kotlin.js.dom.aria.hidden
import org.w3c.dom.*

// region Document structure

public fun NodeBuilder<*>.html(
    klass: String? = null,
    lang: String? = null,
    block: NodeBuilder<HTMLHtmlElement>.() -> Unit = {}
): HTMLHtmlElement = element("html", klass) {
    if (lang != null) { node.lang = lang }
    block()
}

public fun NodeBuilder<*>.head(
    block: NodeBuilder<HTMLHeadElement>.() -> Unit = {}
): HTMLHeadElement = element("head", block = block)

public fun NodeBuilder<*>.body(
    klass: String? = null,
    block: NodeBuilder<HTMLBodyElement>.() -> Unit = {}
): HTMLBodyElement = element("body", klass, block = block)

public fun NodeBuilder<*>.title(
    block: NodeBuilder<HTMLTitleElement>.() -> Unit = {}
): HTMLTitleElement = element("title", block = block)

// endregion

// region Metadata and scripting

public fun NodeBuilder<*>.base(
    href: String? = null,
    target: String? = null,
    block: NodeBuilder<HTMLBaseElement>.() -> Unit = {}
): HTMLBaseElement = element("base") {
    if (href != null) { node.href = href }
    if (target != null) { node.target = target }
    block()
}

public fun NodeBuilder<*>.link(
    href: String? = null,
    rel: String? = null,
    block: NodeBuilder<HTMLLinkElement>.() -> Unit = {}
): HTMLLinkElement = element("link") {
    if (href != null) { node.href = href }
    if (rel != null) { node.rel = rel }
    block()
}

public fun NodeBuilder<*>.meta(
    name: String? = null,
    content: String? = null,
    block: NodeBuilder<HTMLMetaElement>.() -> Unit = {}
): HTMLMetaElement = element("meta") {
    if (name != null) { node.name = name }
    if (content != null) { node.content = content }
    block()
}

public fun NodeBuilder<*>.style(
    block: NodeBuilder<HTMLStyleElement>.() -> Unit = {}
): HTMLStyleElement = element("style", block = block)

public fun NodeBuilder<*>.script(
    src: String? = null,
    block: NodeBuilder<HTMLScriptElement>.() -> Unit = {}
): HTMLScriptElement = element("script") {
    if (src != null) { node.src = src }
    block()
}

public fun NodeBuilder<*>.noscript(
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("noscript", block = block)

// endregion

// region Sections

public fun NodeBuilder<*>.header(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("header", klass, id, block)

public fun NodeBuilder<*>.footer(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("footer", klass, id, block)

public fun NodeBuilder<*>.main(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("main", klass, id, block)

public fun NodeBuilder<*>.nav(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("nav", klass, id, block)

public fun NodeBuilder<*>.section(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("section", klass, id, block)

public fun NodeBuilder<*>.article(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("article", klass, id, block)

public fun NodeBuilder<*>.aside(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("aside", klass, id, block)

public fun NodeBuilder<*>.address(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("address", klass, id, block)

public fun NodeBuilder<*>.hgroup(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("hgroup", klass, id, block)

public fun NodeBuilder<*>.search(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("search", klass, id, block)

// endregion

// region Headings

public fun NodeBuilder<*>.h1(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h1", klass, id, block)

public fun NodeBuilder<*>.h2(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h2", klass, id, block)

public fun NodeBuilder<*>.h3(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h3", klass, id, block)

public fun NodeBuilder<*>.h4(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h4", klass, id, block)

public fun NodeBuilder<*>.h5(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h5", klass, id, block)

public fun NodeBuilder<*>.h6(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLHeadingElement>.() -> Unit = {}
): HTMLHeadingElement = element("h6", klass, id, block)

// endregion

// region Grouping content

public fun NodeBuilder<*>.div(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLDivElement>.() -> Unit = {}
): HTMLDivElement = element("div", klass, id, block)

public fun NodeBuilder<*>.p(
    klass: String? = null,
    block: NodeBuilder<HTMLParagraphElement>.() -> Unit = {}
): HTMLParagraphElement = element("p", klass, block = block)

public fun NodeBuilder<*>.pre(
    klass: String? = null,
    block: NodeBuilder<HTMLPreElement>.() -> Unit = {}
): HTMLPreElement = element("pre", klass, block = block)

public fun NodeBuilder<*>.blockquote(
    klass: String? = null,
    cite: String? = null,
    block: NodeBuilder<HTMLQuoteElement>.() -> Unit = {}
): HTMLQuoteElement = element("blockquote", klass) {
    if (cite != null) { node.cite = cite }
    block()
}

public fun NodeBuilder<*>.figure(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("figure", klass, block = block)

public fun NodeBuilder<*>.figcaption(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("figcaption", klass, block = block)

public fun NodeBuilder<*>.hr(
    klass: String? = null,
    block: NodeBuilder<HTMLHRElement>.() -> Unit = {}
): HTMLHRElement = element("hr", klass, block = block)

// endregion

// region Lists

public fun NodeBuilder<*>.ul(
    klass: String? = null,
    block: NodeBuilder<HTMLUListElement>.() -> Unit = {}
): HTMLUListElement = element("ul", klass, block = block)

public fun NodeBuilder<*>.ol(
    klass: String? = null,
    block: NodeBuilder<HTMLOListElement>.() -> Unit = {}
): HTMLOListElement = element("ol", klass, block = block)

public fun NodeBuilder<*>.li(
    klass: String? = null,
    block: NodeBuilder<HTMLLIElement>.() -> Unit = {}
): HTMLLIElement = element("li", klass, block = block)

public fun NodeBuilder<*>.dl(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("dl", klass, block = block)

public fun NodeBuilder<*>.dt(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("dt", klass, block = block)

public fun NodeBuilder<*>.dd(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("dd", klass, block = block)

public fun NodeBuilder<*>.menu(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("menu", klass, block = block)

// endregion

// region Tables

public fun NodeBuilder<*>.table(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLTableElement>.() -> Unit = {}
): HTMLTableElement = element("table", klass, id, block)

public fun NodeBuilder<*>.caption(
    klass: String? = null,
    block: NodeBuilder<HTMLTableCaptionElement>.() -> Unit = {}
): HTMLTableCaptionElement = element("caption", klass, block = block)

public fun NodeBuilder<*>.thead(
    klass: String? = null,
    block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement = element("thead", klass, block = block)

public fun NodeBuilder<*>.tbody(
    klass: String? = null,
    block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement = element("tbody", klass, block = block)

public fun NodeBuilder<*>.tfoot(
    klass: String? = null,
    block: NodeBuilder<HTMLTableSectionElement>.() -> Unit = {}
): HTMLTableSectionElement = element("tfoot", klass, block = block)

public fun NodeBuilder<*>.tr(
    klass: String? = null,
    block: NodeBuilder<HTMLTableRowElement>.() -> Unit = {}
): HTMLTableRowElement = element("tr", klass, block = block)

public fun NodeBuilder<*>.th(
    klass: String? = null,
    scope: String? = null,
    block: NodeBuilder<HTMLTableCellElement>.() -> Unit = {}
): HTMLTableCellElement = element("th", klass) {
    if (scope != null) { node.scope = scope }
    block()
}

public fun NodeBuilder<*>.td(
    klass: String? = null,
    block: NodeBuilder<HTMLTableCellElement>.() -> Unit = {}
): HTMLTableCellElement = element("td", klass, block = block)

public fun NodeBuilder<*>.colgroup(
    klass: String? = null,
    block: NodeBuilder<HTMLTableColElement>.() -> Unit = {}
): HTMLTableColElement = element("colgroup", klass, block = block)

public fun NodeBuilder<*>.col(
    klass: String? = null,
    span: Int? = null,
    block: NodeBuilder<HTMLTableColElement>.() -> Unit = {}
): HTMLTableColElement = element("col", klass) {
    if (span != null) { node.span = span }
    block()
}

// endregion

// region Text-level semantics

public fun NodeBuilder<*>.span(
    klass: String? = null,
    block: NodeBuilder<HTMLSpanElement>.() -> Unit = {}
): HTMLSpanElement = element("span", klass, block = block)

public fun NodeBuilder<*>.a(
    klass: String? = null,
    href: String? = null,
    target: String? = null,
    block: NodeBuilder<HTMLAnchorElement>.() -> Unit = {}
): HTMLAnchorElement = element("a", klass) {
    if (href != null) { node.href = href }
    if (target != null) { node.target = target }
    block()
}

public fun NodeBuilder<*>.strong(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("strong", klass, block = block)

public fun NodeBuilder<*>.em(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("em", klass, block = block)

public fun NodeBuilder<*>.b(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("b", klass, block = block)

public fun NodeBuilder<*>.i(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("i", klass, block = block)

public fun NodeBuilder<*>.u(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("u", klass, block = block)

public fun NodeBuilder<*>.s(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("s", klass, block = block)

public fun NodeBuilder<*>.small(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("small", klass, block = block)

public fun NodeBuilder<*>.mark(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("mark", klass, block = block)

public fun NodeBuilder<*>.sub(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("sub", klass, block = block)

public fun NodeBuilder<*>.sup(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("sup", klass, block = block)

public fun NodeBuilder<*>.abbr(
    klass: String? = null,
    title: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("abbr", klass) {
    if (title != null) { node.title = title }
    block()
}

public fun NodeBuilder<*>.cite(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("cite", klass, block = block)

public fun NodeBuilder<*>.code(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("code", klass, block = block)

public fun NodeBuilder<*>.dfn(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("dfn", klass, block = block)

public fun NodeBuilder<*>.kbd(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("kbd", klass, block = block)

public fun NodeBuilder<*>.samp(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("samp", klass, block = block)

public fun NodeBuilder<*>.`var`(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("var", klass, block = block)

public fun NodeBuilder<*>.q(
    klass: String? = null,
    cite: String? = null,
    block: NodeBuilder<HTMLQuoteElement>.() -> Unit = {}
): HTMLQuoteElement = element("q", klass) {
    if (cite != null) { node.cite = cite }
    block()
}

public fun NodeBuilder<*>.time(
    klass: String? = null,
    dateTime: String? = null,
    block: NodeBuilder<HTMLTimeElement>.() -> Unit = {}
): HTMLTimeElement = element("time", klass) {
    if (dateTime != null) { node.dateTime = dateTime }
    block()
}

public fun NodeBuilder<*>.data(
    klass: String? = null,
    value: String? = null,
    block: NodeBuilder<HTMLDataElement>.() -> Unit = {}
): HTMLDataElement = element("data", klass) {
    if (value != null) { node.value = value }
    block()
}

public fun NodeBuilder<*>.ins(
    klass: String? = null,
    cite: String? = null,
    dateTime: String? = null,
    block: NodeBuilder<HTMLModElement>.() -> Unit = {}
): HTMLModElement = element("ins", klass) {
    if (cite != null) { node.cite = cite }
    if (dateTime != null) { node.dateTime = dateTime }
    block()
}

public fun NodeBuilder<*>.del(
    klass: String? = null,
    cite: String? = null,
    dateTime: String? = null,
    block: NodeBuilder<HTMLModElement>.() -> Unit = {}
): HTMLModElement = element("del", klass) {
    if (cite != null) { node.cite = cite }
    if (dateTime != null) { node.dateTime = dateTime }
    block()
}

public fun NodeBuilder<*>.ruby(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("ruby", klass, block = block)

public fun NodeBuilder<*>.rt(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("rt", klass, block = block)

public fun NodeBuilder<*>.rp(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("rp", klass, block = block)

public fun NodeBuilder<*>.bdi(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("bdi", klass, block = block)

public fun NodeBuilder<*>.bdo(
    klass: String? = null,
    dir: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("bdo", klass) {
    if (dir != null) { node.dir = dir }
    block()
}

public fun NodeBuilder<*>.br(
    block: NodeBuilder<HTMLBRElement>.() -> Unit = {}
): HTMLBRElement = element("br", block = block)

public fun NodeBuilder<*>.wbr(
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("wbr", block = block)

// endregion

// region Forms

public fun NodeBuilder<*>.form(
    klass: String? = null,
    id: String? = null,
    action: String? = null,
    method: String? = null,
    block: NodeBuilder<HTMLFormElement>.() -> Unit = {}
): HTMLFormElement = element("form", klass, id) {
    if (action != null) { node.action = action }
    if (method != null) { node.method = method }
    block()
}

public fun NodeBuilder<*>.fieldset(
    klass: String? = null,
    block: NodeBuilder<HTMLFieldSetElement>.() -> Unit = {}
): HTMLFieldSetElement = element("fieldset", klass, block = block)

public fun NodeBuilder<*>.legend(
    klass: String? = null,
    block: NodeBuilder<HTMLLegendElement>.() -> Unit = {}
): HTMLLegendElement = element("legend", klass, block = block)

public fun NodeBuilder<*>.label(
    klass: String? = null,
    htmlFor: String? = null,
    block: NodeBuilder<HTMLLabelElement>.() -> Unit = {}
): HTMLLabelElement = element("label", klass) {
    if (htmlFor != null) { node.htmlFor = htmlFor }
    block()
}

public fun NodeBuilder<*>.input(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    type: String? = null,
    placeholder: String? = null,
    value: String? = null,
    block: NodeBuilder<HTMLInputElement>.() -> Unit = {}
): HTMLInputElement = element("input", klass, id) {
    if (name != null) { node.name = name }
    if (type != null) { node.type = type }
    if (placeholder != null) { node.placeholder = placeholder }
    if (value != null) { node.value = value }
    block()
}

public fun NodeBuilder<*>.button(
    klass: String? = null,
    id: String? = null,
    type: String? = null,
    block: NodeBuilder<HTMLButtonElement>.() -> Unit = {}
): HTMLButtonElement = element("button", klass, id) {
    if (type != null) { node.type = type }
    block()
}

public fun NodeBuilder<*>.select(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    block: NodeBuilder<HTMLSelectElement>.() -> Unit = {}
): HTMLSelectElement = element("select", klass, id) {
    if (name != null) { node.name = name }
    block()
}

public fun NodeBuilder<*>.option(
    klass: String? = null,
    value: String? = null,
    block: NodeBuilder<HTMLOptionElement>.() -> Unit = {}
): HTMLOptionElement = element("option", klass) {
    if (value != null) { node.value = value }
    block()
}

public fun NodeBuilder<*>.optgroup(
    klass: String? = null,
    label: String? = null,
    block: NodeBuilder<HTMLOptGroupElement>.() -> Unit = {}
): HTMLOptGroupElement = element("optgroup", klass) {
    if (label != null) { node.label = label }
    block()
}

public fun NodeBuilder<*>.textarea(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    placeholder: String? = null,
    block: NodeBuilder<HTMLTextAreaElement>.() -> Unit = {}
): HTMLTextAreaElement = element("textarea", klass, id) {
    if (name != null) { node.name = name }
    if (placeholder != null) { node.placeholder = placeholder }
    block()
}

public fun NodeBuilder<*>.output(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    block: NodeBuilder<HTMLOutputElement>.() -> Unit = {}
): HTMLOutputElement = element("output", klass, id) {
    if (name != null) { node.name = name }
    block()
}

public fun NodeBuilder<*>.datalist(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLDataListElement>.() -> Unit = {}
): HTMLDataListElement = element("datalist", klass, id, block)

public fun NodeBuilder<*>.meter(
    klass: String? = null,
    value: Double? = null,
    min: Double? = null,
    max: Double? = null,
    block: NodeBuilder<HTMLMeterElement>.() -> Unit = {}
): HTMLMeterElement = element("meter", klass) {
    if (value != null) { node.value = value }
    if (min != null) { node.min = min }
    if (max != null) { node.max = max }
    block()
}

public fun NodeBuilder<*>.progress(
    klass: String? = null,
    value: Double? = null,
    max: Double? = null,
    block: NodeBuilder<HTMLProgressElement>.() -> Unit = {}
): HTMLProgressElement = element("progress", klass) {
    if (value != null) { node.value = value }
    if (max != null) { node.max = max }
    block()
}

// endregion

// region Embedded content

public fun NodeBuilder<*>.img(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    alt: String? = null,
    block: NodeBuilder<HTMLImageElement>.() -> Unit = {}
): HTMLImageElement = element("img", klass, id) {
    if (src != null) { node.src = src }
    if (alt != null) { node.alt = alt }
    block()
}

public fun NodeBuilder<*>.picture(
    klass: String? = null,
    block: NodeBuilder<HTMLPictureElement>.() -> Unit = {}
): HTMLPictureElement = element("picture", klass, block = block)

public fun NodeBuilder<*>.source(
    src: String? = null,
    type: String? = null,
    srcset: String? = null,
    media: String? = null,
    block: NodeBuilder<HTMLSourceElement>.() -> Unit = {}
): HTMLSourceElement = element("source") {
    if (src != null) { node.src = src }
    if (type != null) { node.type = type }
    if (srcset != null) { node.srcset = srcset }
    if (media != null) { node.media = media }
    block()
}

public fun NodeBuilder<*>.iframe(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    block: NodeBuilder<HTMLIFrameElement>.() -> Unit = {}
): HTMLIFrameElement = element("iframe", klass, id) {
    if (src != null) { node.src = src }
    block()
}

public fun NodeBuilder<*>.embed(
    klass: String? = null,
    src: String? = null,
    type: String? = null,
    block: NodeBuilder<HTMLEmbedElement>.() -> Unit = {}
): HTMLEmbedElement = element("embed", klass) {
    if (src != null) { node.src = src }
    if (type != null) { node.type = type }
    block()
}

public fun NodeBuilder<*>.`object`(
    klass: String? = null,
    data: String? = null,
    type: String? = null,
    block: NodeBuilder<HTMLObjectElement>.() -> Unit = {}
): HTMLObjectElement = element("object", klass) {
    if (data != null) { node.data = data }
    if (type != null) { node.type = type }
    block()
}

public fun NodeBuilder<*>.video(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    block: NodeBuilder<HTMLVideoElement>.() -> Unit = {}
): HTMLVideoElement = element("video", klass, id) {
    if (src != null) { node.src = src }
    block()
}

public fun NodeBuilder<*>.audio(
    klass: String? = null,
    id: String? = null,
    src: String? = null,
    block: NodeBuilder<HTMLAudioElement>.() -> Unit = {}
): HTMLAudioElement = element("audio", klass, id) {
    if (src != null) { node.src = src }
    block()
}

public fun NodeBuilder<*>.track(
    src: String? = null,
    kind: String? = null,
    srclang: String? = null,
    label: String? = null,
    block: NodeBuilder<HTMLTrackElement>.() -> Unit = {}
): HTMLTrackElement = element("track") {
    if (src != null) { node.src = src }
    if (kind != null) { node.kind = kind }
    if (srclang != null) { node.srclang = srclang }
    if (label != null) { node.label = label }
    block()
}

public fun NodeBuilder<*>.canvas(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLCanvasElement>.() -> Unit = {}
): HTMLCanvasElement = element("canvas", klass, id, block)

public fun NodeBuilder<*>.map(
    klass: String? = null,
    id: String? = null,
    name: String? = null,
    block: NodeBuilder<HTMLMapElement>.() -> Unit = {}
): HTMLMapElement = element("map", klass, id) {
    if (name != null) { node.name = name }
    block()
}

public fun NodeBuilder<*>.area(
    block: NodeBuilder<HTMLAreaElement>.() -> Unit = {}
): HTMLAreaElement = element("area", block = block)

// endregion

// region Interactive

public fun NodeBuilder<*>.details(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLDetailsElement>.() -> Unit = {}
): HTMLDetailsElement = element("details", klass, id, block)

public fun NodeBuilder<*>.summary(
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
): HTMLElement = element("summary", klass, block = block)

public fun NodeBuilder<*>.dialog(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<HTMLDialogElement>.() -> Unit = {}
): HTMLDialogElement = element("dialog", klass, id, block)

// endregion

// region Template and slots

/**
 * Creates a `<template>` element.
 *
 * The [block] builds into [HTMLTemplateElement.content], not into the element itself,
 * so that cloning the content yields the built nodes.
 * The `<template>` element is therefore out of reach inside the [block],
 * and whatever belongs to the element itself is passed as a parameter instead:
 *
 * ```
 * template(
 *     id = "row-template",
 *     klass = "row",
 *     attributes = { setAttribute("data-kind", "row") }
 * ) {
 *     tr { td("name") } // built into the content
 * }
 * ```
 *
 * Note: unlike in the other element builders, the first positional parameter is the [id],
 * not the [klass], as an id is what a template is usually looked up by.
 *
 * @param id the id of the `<template>` element.
 * @param klass the class of the `<template>` element.
 * @param attributes configures the `<template>` element itself,
 *   like [NodeBuilder.attributes] does for the other elements; it runs before the [block].
 * @param block builds the [HTMLTemplateElement.content].
 */
public fun NodeBuilder<*>.template(
    id: String? = null,
    klass: String? = null,
    attributes: HTMLTemplateElement.() -> Unit = {},
    block: NodeBuilder<DocumentFragment>.() -> Unit = {}
): HTMLTemplateElement = element<HTMLTemplateElement>("template", klass, id) {
    node.apply(attributes)
    NodeBuilder(node.content).block()
}

public fun NodeBuilder<*>.slot(
    klass: String? = null,
    name: String? = null,
    block: NodeBuilder<HTMLSlotElement>.() -> Unit = {}
): HTMLSlotElement = element("slot", klass) {
    if (name != null) { node.name = name }
    block()
}

// endregion

// region Helpers

public fun NodeBuilder<*>.icon(
    name: String,
    klass: String? = null,
    block: NodeBuilder<HTMLElement>.() -> Unit = {}
) : HTMLElement = i(klass) {
    aria.hidden = true
    +name
    block()
}

// endregion
