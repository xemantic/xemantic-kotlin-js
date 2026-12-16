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

package com.xemantic.kotlin.js.dom.svg

import com.xemantic.kotlin.js.dom.NodeBuilder
import com.xemantic.kotlin.js.dom.appendElementNs
import org.w3c.dom.Node
import org.w3c.dom.svg.*
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

public inline fun <T : SVGElement> NodeBuilder<*>.svgElement(
    name: String,
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<T>.() -> Unit = {}
): T {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return node.appendSvgElement(name, klass, id) {
        NodeBuilder(it).block()
    }
}

/**
 * The [appendElementNs] of an SVG element,
 * keeping the namespace out of every inlined [svgElement] call.
 */
@PublishedApi
internal fun <T : SVGElement> Node.appendSvgElement(
    name: String,
    klass: String?,
    id: String?,
    block: (T) -> Unit
): T {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return appendElementNs("http://www.w3.org/2000/svg", name, klass, id, block)
}

// Container / Structural

public inline fun NodeBuilder<*>.svg(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGSVGElement>.() -> Unit = {}
): SVGSVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("svg", klass, id, block)
}

public inline fun NodeBuilder<*>.g(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGGElement>.() -> Unit = {}
): SVGGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("g", klass, id, block)
}

public inline fun NodeBuilder<*>.defs(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGDefsElement>.() -> Unit = {}
): SVGDefsElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("defs", klass, id, block)
}

public inline fun NodeBuilder<*>.symbol(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGSymbolElement>.() -> Unit = {}
): SVGSymbolElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("symbol", klass, id, block)
}

public inline fun NodeBuilder<*>.use(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGUseElement>.() -> Unit = {}
): SVGUseElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("use", klass, id, block)
}

public inline fun NodeBuilder<*>.switch(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGSwitchElement>.() -> Unit = {}
): SVGSwitchElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("switch", klass, id, block)
}

public inline fun NodeBuilder<*>.foreignObject(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGForeignObjectElement>.() -> Unit = {}
): SVGForeignObjectElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("foreignObject", klass, id, block)
}

// Shape

public inline fun NodeBuilder<*>.circle(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGCircleElement>.() -> Unit = {}
): SVGCircleElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("circle", klass, id, block)
}

public inline fun NodeBuilder<*>.ellipse(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGEllipseElement>.() -> Unit = {}
): SVGEllipseElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("ellipse", klass, id, block)
}

public inline fun NodeBuilder<*>.line(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGLineElement>.() -> Unit = {}
): SVGLineElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("line", klass, id, block)
}

public inline fun NodeBuilder<*>.path(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGPathElement>.() -> Unit = {}
): SVGPathElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("path", klass, id, block)
}

public inline fun NodeBuilder<*>.polygon(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGPolygonElement>.() -> Unit = {}
): SVGPolygonElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("polygon", klass, id, block)
}

public inline fun NodeBuilder<*>.polyline(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGPolylineElement>.() -> Unit = {}
): SVGPolylineElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("polyline", klass, id, block)
}

public inline fun NodeBuilder<*>.rect(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGRectElement>.() -> Unit = {}
): SVGRectElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("rect", klass, id, block)
}

// Text

public inline fun NodeBuilder<*>.text(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGTextElement>.() -> Unit = {}
): SVGTextElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("text", klass, id, block)
}

public inline fun NodeBuilder<*>.tspan(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGTSpanElement>.() -> Unit = {}
): SVGTSpanElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("tspan", klass, id, block)
}

public inline fun NodeBuilder<*>.textPath(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGTextPathElement>.() -> Unit = {}
): SVGTextPathElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("textPath", klass, id, block)
}

// Gradient / Paint

public inline fun NodeBuilder<*>.linearGradient(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGLinearGradientElement>.() -> Unit = {}
): SVGLinearGradientElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("linearGradient", klass, id, block)
}

public inline fun NodeBuilder<*>.radialGradient(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGRadialGradientElement>.() -> Unit = {}
): SVGRadialGradientElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("radialGradient", klass, id, block)
}

public inline fun NodeBuilder<*>.stop(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGStopElement>.() -> Unit = {}
): SVGStopElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("stop", klass, block = block)
}

public inline fun NodeBuilder<*>.pattern(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGPatternElement>.() -> Unit = {}
): SVGPatternElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("pattern", klass, id, block)
}

public inline fun NodeBuilder<*>.marker(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGMarkerElement>.() -> Unit = {}
): SVGMarkerElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("marker", klass, id, block)
}

// Clipping / Masking

public inline fun NodeBuilder<*>.clipPath(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("clipPath", klass, id, block)
}

public inline fun NodeBuilder<*>.mask(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("mask", klass, id, block)
}

// Image

public inline fun NodeBuilder<*>.image(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGImageElement>.() -> Unit = {}
): SVGImageElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("image", klass, id, block)
}

// Link

public inline fun NodeBuilder<*>.a(
    klass: String? = null,
    id: String? = null,
    href: String? = null,
    target: String? = null,
    crossinline block: NodeBuilder<SVGAElement>.() -> Unit = {}
): SVGAElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("a", klass, id) {
        if (href != null) { node.setAttribute("href", href) }
        if (target != null) { node.setAttribute("target", target) }
        block()
    }
}

// Filter

public inline fun NodeBuilder<*>.filter(
    klass: String? = null,
    id: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("filter", klass, id, block)
}

public inline fun NodeBuilder<*>.feBlend(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feBlend", klass, block = block)
}

public inline fun NodeBuilder<*>.feColorMatrix(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feColorMatrix", klass, block = block)
}

public inline fun NodeBuilder<*>.feComponentTransfer(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feComponentTransfer", klass, block = block)
}

public inline fun NodeBuilder<*>.feComposite(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feComposite", klass, block = block)
}

public inline fun NodeBuilder<*>.feConvolveMatrix(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feConvolveMatrix", klass, block = block)
}

public inline fun NodeBuilder<*>.feDiffuseLighting(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feDiffuseLighting", klass, block = block)
}

public inline fun NodeBuilder<*>.feDisplacementMap(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feDisplacementMap", klass, block = block)
}

public inline fun NodeBuilder<*>.feDistantLight(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feDistantLight", block = block)
}

public inline fun NodeBuilder<*>.feFlood(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feFlood", klass, block = block)
}

public inline fun NodeBuilder<*>.feFuncA(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feFuncA", block = block)
}

public inline fun NodeBuilder<*>.feFuncB(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feFuncB", block = block)
}

public inline fun NodeBuilder<*>.feFuncG(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feFuncG", block = block)
}

public inline fun NodeBuilder<*>.feFuncR(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feFuncR", block = block)
}

public inline fun NodeBuilder<*>.feGaussianBlur(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feGaussianBlur", klass, block = block)
}

public inline fun NodeBuilder<*>.feImage(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feImage", klass, block = block)
}

public inline fun NodeBuilder<*>.feMerge(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feMerge", klass, block = block)
}

public inline fun NodeBuilder<*>.feMergeNode(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feMergeNode", block = block)
}

public inline fun NodeBuilder<*>.feMorphology(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feMorphology", klass, block = block)
}

public inline fun NodeBuilder<*>.feOffset(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feOffset", klass, block = block)
}

public inline fun NodeBuilder<*>.fePointLight(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("fePointLight", block = block)
}

public inline fun NodeBuilder<*>.feSpecularLighting(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feSpecularLighting", klass, block = block)
}

public inline fun NodeBuilder<*>.feSpotLight(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feSpotLight", block = block)
}

public inline fun NodeBuilder<*>.feTile(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feTile", klass, block = block)
}

public inline fun NodeBuilder<*>.feTurbulence(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("feTurbulence", klass, block = block)
}

// Animation

public inline fun NodeBuilder<*>.animate(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("animate", block = block)
}

public inline fun NodeBuilder<*>.animateMotion(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("animateMotion", block = block)
}

public inline fun NodeBuilder<*>.animateTransform(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("animateTransform", block = block)
}

public inline fun NodeBuilder<*>.set(
    crossinline block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("set", block = block)
}

// Descriptive

public inline fun NodeBuilder<*>.title(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGTitleElement>.() -> Unit = {}
): SVGTitleElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("title", klass, block = block)
}

public inline fun NodeBuilder<*>.desc(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGDescElement>.() -> Unit = {}
): SVGDescElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("desc", klass, block = block)
}

public inline fun NodeBuilder<*>.metadata(
    klass: String? = null,
    crossinline block: NodeBuilder<SVGMetadataElement>.() -> Unit = {}
): SVGMetadataElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("metadata", klass, block = block)
}

// Style / Script / View

public inline fun NodeBuilder<*>.style(
    crossinline block: NodeBuilder<SVGStyleElement>.() -> Unit = {}
): SVGStyleElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("style", block = block)
}

public inline fun NodeBuilder<*>.script(
    crossinline block: NodeBuilder<SVGScriptElement>.() -> Unit = {}
): SVGScriptElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("script", block = block)
}

public inline fun NodeBuilder<*>.view(
    id: String? = null,
    crossinline block: NodeBuilder<SVGViewElement>.() -> Unit = {}
): SVGViewElement {
    contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }
    return svgElement("view", id = id, block = block)
}
