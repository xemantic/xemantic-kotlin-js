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
import org.w3c.dom.svg.*

public fun <T : SVGElement> NodeBuilder<*>.svgElement(
    name: String,
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<T>.() -> Unit = {}
): T = elementNs("http://www.w3.org/2000/svg", name, klass, id, block)

// Container / Structural

public fun NodeBuilder<*>.svg(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGSVGElement>.() -> Unit = {}
): SVGSVGElement = svgElement("svg", klass, id, block)

public fun NodeBuilder<*>.g(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGGElement>.() -> Unit = {}
): SVGGElement = svgElement("g", klass, id, block)

public fun NodeBuilder<*>.defs(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGDefsElement>.() -> Unit = {}
): SVGDefsElement = svgElement("defs", klass, id, block)

public fun NodeBuilder<*>.symbol(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGSymbolElement>.() -> Unit = {}
): SVGSymbolElement = svgElement("symbol", klass, id, block)

public fun NodeBuilder<*>.use(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGUseElement>.() -> Unit = {}
): SVGUseElement = svgElement("use", klass, id, block)

public fun NodeBuilder<*>.switch(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGSwitchElement>.() -> Unit = {}
): SVGSwitchElement = svgElement("switch", klass, id, block)

public fun NodeBuilder<*>.foreignObject(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGForeignObjectElement>.() -> Unit = {}
): SVGForeignObjectElement = svgElement("foreignObject", klass, id, block)

// Shape

public fun NodeBuilder<*>.circle(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGCircleElement>.() -> Unit = {}
): SVGCircleElement = svgElement("circle", klass, id, block)

public fun NodeBuilder<*>.ellipse(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGEllipseElement>.() -> Unit = {}
): SVGEllipseElement = svgElement("ellipse", klass, id, block)

public fun NodeBuilder<*>.line(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGLineElement>.() -> Unit = {}
): SVGLineElement = svgElement("line", klass, id, block)

public fun NodeBuilder<*>.path(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGPathElement>.() -> Unit = {}
): SVGPathElement = svgElement("path", klass, id, block)

public fun NodeBuilder<*>.polygon(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGPolygonElement>.() -> Unit = {}
): SVGPolygonElement = svgElement("polygon", klass, id, block)

public fun NodeBuilder<*>.polyline(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGPolylineElement>.() -> Unit = {}
): SVGPolylineElement = svgElement("polyline", klass, id, block)

public fun NodeBuilder<*>.rect(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGRectElement>.() -> Unit = {}
): SVGRectElement = svgElement("rect", klass, id, block)

// Text

public fun NodeBuilder<*>.text(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGTextElement>.() -> Unit = {}
): SVGTextElement = svgElement("text", klass, id, block)

public fun NodeBuilder<*>.tspan(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGTSpanElement>.() -> Unit = {}
): SVGTSpanElement = svgElement("tspan", klass, id, block)

public fun NodeBuilder<*>.textPath(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGTextPathElement>.() -> Unit = {}
): SVGTextPathElement = svgElement("textPath", klass, id, block)

// Gradient / Paint

public fun NodeBuilder<*>.linearGradient(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGLinearGradientElement>.() -> Unit = {}
): SVGLinearGradientElement = svgElement("linearGradient", klass, id, block)

public fun NodeBuilder<*>.radialGradient(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGRadialGradientElement>.() -> Unit = {}
): SVGRadialGradientElement = svgElement("radialGradient", klass, id, block)

public fun NodeBuilder<*>.stop(
    klass: String? = null,
    block: NodeBuilder<SVGStopElement>.() -> Unit = {}
): SVGStopElement = svgElement("stop", klass, block = block)

public fun NodeBuilder<*>.pattern(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGPatternElement>.() -> Unit = {}
): SVGPatternElement = svgElement("pattern", klass, id, block)

public fun NodeBuilder<*>.marker(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGMarkerElement>.() -> Unit = {}
): SVGMarkerElement = svgElement("marker", klass, id, block)

// Clipping / Masking

public fun NodeBuilder<*>.clipPath(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("clipPath", klass, id, block)

public fun NodeBuilder<*>.mask(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("mask", klass, id, block)

// Image

public fun NodeBuilder<*>.image(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGImageElement>.() -> Unit = {}
): SVGImageElement = svgElement("image", klass, id, block)

// Link

public fun NodeBuilder<*>.a(
    klass: String? = null,
    id: String? = null,
    href: String? = null,
    target: String? = null,
    block: NodeBuilder<SVGAElement>.() -> Unit = {}
): SVGAElement = svgElement("a", klass, id) {
    if (href != null) { node.setAttribute("href", href) }
    if (target != null) { node.setAttribute("target", target) }
    block()
}

// Filter

public fun NodeBuilder<*>.filter(
    klass: String? = null,
    id: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("filter", klass, id, block)

public fun NodeBuilder<*>.feBlend(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feBlend", klass, block = block)

public fun NodeBuilder<*>.feColorMatrix(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feColorMatrix", klass, block = block)

public fun NodeBuilder<*>.feComponentTransfer(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feComponentTransfer", klass, block = block)

public fun NodeBuilder<*>.feComposite(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feComposite", klass, block = block)

public fun NodeBuilder<*>.feConvolveMatrix(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feConvolveMatrix", klass, block = block)

public fun NodeBuilder<*>.feDiffuseLighting(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feDiffuseLighting", klass, block = block)

public fun NodeBuilder<*>.feDisplacementMap(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feDisplacementMap", klass, block = block)

public fun NodeBuilder<*>.feDistantLight(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feDistantLight", block = block)

public fun NodeBuilder<*>.feFlood(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feFlood", klass, block = block)

public fun NodeBuilder<*>.feFuncA(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feFuncA", block = block)

public fun NodeBuilder<*>.feFuncB(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feFuncB", block = block)

public fun NodeBuilder<*>.feFuncG(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feFuncG", block = block)

public fun NodeBuilder<*>.feFuncR(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feFuncR", block = block)

public fun NodeBuilder<*>.feGaussianBlur(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feGaussianBlur", klass, block = block)

public fun NodeBuilder<*>.feImage(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feImage", klass, block = block)

public fun NodeBuilder<*>.feMerge(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feMerge", klass, block = block)

public fun NodeBuilder<*>.feMergeNode(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feMergeNode", block = block)

public fun NodeBuilder<*>.feMorphology(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feMorphology", klass, block = block)

public fun NodeBuilder<*>.feOffset(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feOffset", klass, block = block)

public fun NodeBuilder<*>.fePointLight(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("fePointLight", block = block)

public fun NodeBuilder<*>.feSpecularLighting(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feSpecularLighting", klass, block = block)

public fun NodeBuilder<*>.feSpotLight(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feSpotLight", block = block)

public fun NodeBuilder<*>.feTile(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feTile", klass, block = block)

public fun NodeBuilder<*>.feTurbulence(
    klass: String? = null,
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("feTurbulence", klass, block = block)

// Animation

public fun NodeBuilder<*>.animate(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("animate", block = block)

public fun NodeBuilder<*>.animateMotion(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("animateMotion", block = block)

public fun NodeBuilder<*>.animateTransform(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("animateTransform", block = block)

public fun NodeBuilder<*>.set(
    block: NodeBuilder<SVGElement>.() -> Unit = {}
): SVGElement = svgElement("set", block = block)

// Descriptive

public fun NodeBuilder<*>.title(
    klass: String? = null,
    block: NodeBuilder<SVGTitleElement>.() -> Unit = {}
): SVGTitleElement = svgElement("title", klass, block = block)

public fun NodeBuilder<*>.desc(
    klass: String? = null,
    block: NodeBuilder<SVGDescElement>.() -> Unit = {}
): SVGDescElement = svgElement("desc", klass, block = block)

public fun NodeBuilder<*>.metadata(
    klass: String? = null,
    block: NodeBuilder<SVGMetadataElement>.() -> Unit = {}
): SVGMetadataElement = svgElement("metadata", klass, block = block)

// Style / Script / View

public fun NodeBuilder<*>.style(
    block: NodeBuilder<SVGStyleElement>.() -> Unit = {}
): SVGStyleElement = svgElement("style", block = block)

public fun NodeBuilder<*>.script(
    block: NodeBuilder<SVGScriptElement>.() -> Unit = {}
): SVGScriptElement = svgElement("script", block = block)

public fun NodeBuilder<*>.view(
    id: String? = null,
    block: NodeBuilder<SVGViewElement>.() -> Unit = {}
): SVGViewElement = svgElement("view", id = id, block = block)
