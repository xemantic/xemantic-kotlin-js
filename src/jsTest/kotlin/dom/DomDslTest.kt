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

import com.xemantic.kotlin.js.dom.aria.aria
import com.xemantic.kotlin.js.dom.aria.label
import com.xemantic.kotlin.js.dom.aria.role
import com.xemantic.kotlin.js.dom.html.*
import com.xemantic.kotlin.js.dom.svg.g
import com.xemantic.kotlin.js.dom.svg.svg
import com.xemantic.kotlin.test.assert
import com.xemantic.kotlin.test.coroutines.should
import com.xemantic.kotlin.test.have
import com.xemantic.kotlin.test.sameAsHtml
import com.xemantic.markanywhere.js.toSemanticEvents
import com.xemantic.markanywhere.render.renderHtml
import kotlinx.browser.document
import kotlinx.coroutines.test.runTest
import org.w3c.dom.Element
import org.w3c.dom.HTMLTemplateElement
import org.w3c.dom.Text
import org.w3c.dom.get
import kotlin.test.Test

class DomDslTest {

    @Test
    fun `should create HTML element`() = runTest {
        // when
        val html = nodes.html(lang = "en") {
            body {
                div("foo") {
                    button("large") {
                        aria.label = "Hello World"
                        dataset["myTest"] = "hello-button"
                        +"Hello World"
                    }
                    a(href = "https://example.com")
                    "my:component"("bar", id = "component-1") {
                        div("foo")
                    }
                }
            }
        }

        // then
        html.toSemanticEvents().renderHtml() sameAsHtml """
            <html lang="en">
              <body>
                <div class="foo">
                  <button class="large" aria-label="Hello World" data-my-test="hello-button">Hello World</button><a href="https://example.com"></a>
                  <my:component class="bar" id="component-1">
                    <div class="foo">
                    </div>
                  </my:component>
                </div>
              </body>
            </html>
        """.trimIndent()
    }

    @Test
    fun `should create login form`() = runTest {
        // when
        val form = nodes.form("app-login") {
            aria.label = "Login"

            div("field label border round prefix") {
                icon("mail")
                input("large border", name = "username", type = "text") {
                    aria.label = "Username"
                }
                label { +"Username" }
            }

            div("field label border round prefix") {
                icon("key")
                input("large border", name = "password", type = "password") {
                    aria.label = "Password"
                }
                label { +"Password" }
            }

            nav("no-space") {
                button("large", type = "submit") {
                    aria.label = "Submit"
                    +"Submit"
                }
            }

            progress("circle") {
                role = "progressbar"
                aria.label = "Loading"
                hidden = true
            }

            div("snackbar") {
                role = "alert"
                icon("warning")
            }

        }

        // then
        form.toSemanticEvents().renderHtml() sameAsHtml """
            <form class="app-login" aria-label="Login">
              <div class="field label border round prefix">
                <i aria-hidden="true">mail</i><input class="large border" name="username" type="text" aria-label="Username"/><label>Username</label>
              </div>
              <div class="field label border round prefix">
                <i aria-hidden="true">key</i><input class="large border" name="password" type="password" aria-label="Password" data-markanywhere-redacted="empty"/><label>Password</label>
              </div>
              <nav class="no-space">
                <button class="large" type="submit" aria-label="Submit">Submit</button>
              </nav>
              <progress class="circle" role="progressbar" aria-label="Loading" hidden=""></progress>
              <div class="snackbar" role="alert">
                <i aria-hidden="true">warning</i>
              </div>
            </form>
        """.trimIndent()
    }

    @Test
    fun `should apply block to icon element`() = runTest {
        // when
        val icon = nodes.icon("star", klass = "small") {
            dataset["testId"] = "star-icon"
            aria.label = "favorite"
        }

        // then
        icon.toSemanticEvents().renderHtml() sameAsHtml """
            <i class="small" aria-hidden="true" data-test-id="star-icon" aria-label="favorite">star</i>
        """.trimIndent()
    }

    @Test
    fun `should replace contents of existing HTML element when invoked`() = runTest {
        // given
        val body = nodes.body {
            p { +"original" }
        }

        // when
        body {
            div("foo") {
                +"Hello World"
            }
        }

        // then
        body.toSemanticEvents().renderHtml() sameAsHtml """
            <body>
              <div class="foo">
                Hello World
              </div>
            </body>
        """.trimIndent()
    }

    @Test
    fun `should append to newly created HTML element`() = runTest {
        // given
        val element = document.createElement("article")

        // when
        element {
            div("foo") {
                +"Hello World"
            }
        }

        // then
        element.toSemanticEvents().renderHtml() sameAsHtml """
            <article>
              <div class="foo">
                Hello World
              </div>
            </article>
        """.trimIndent()
    }

    @Test
    fun `should set and get data attributes`() = runTest {
        // when
        val div = nodes.div {
            dataset["foo"] = "bar"
            dataset["otherAttribute"] = "value2"
        }

        // then
        div.toSemanticEvents().renderHtml() sameAsHtml """
          <div data-foo="bar" data-other-attribute="value2">
          </div>
        """.trimIndent()
    }

    @Test
    fun `should return null for non-existent data attribute`() = runTest {
        nodes.div {
            assert(dataset["nonexistent"] == null)
        }
    }

    @Test
    fun `should clear data attribute when set to null`() = runTest {
        val element = nodes.div {
            dataset["test"] = "hello"
            dataset["test"] = null
        }
        assert(element.dataset["test"] == null)
    }

    @Test
    fun `should clear camelCase data attribute when set to null`() = runTest {
        val element = nodes.div {
            dataset["testValue"] = "hello"
            dataset["testValue"] = null
        }
        assert(element.dataset["testValue"] == null)
    }

    @Test
    fun `should set and get hidden property`() {
        // given
        val element = nodes.div {
            hidden = true
        }
        assert(element.hidden)

        // when
        element + {
            hidden = false
        }
        
        // then
        assert(!element.hidden)
    }

    @Test
    fun `should set style properties`() = runTest {
        // when
        val element = nodes.div {
            style.color = "red"
            style.backgroundColor = "blue"
        }

        // then
        element.toSemanticEvents().renderHtml() sameAsHtml """
            <div style="color: red; background-color: blue;">
            </div>
        """.trimIndent()
    }

    @Test
    fun `should mutate style without clearing children`() = runTest {
        // given
        val element = nodes.div {
            style.color = "red"
            p { +"kept" }
        }

        // when
        element + {
            style.color = "green"
        }

        // then
        element.toSemanticEvents().renderHtml() sameAsHtml """
            <div style="color: green;">
              <p>
                kept
              </p>
            </div>
        """.trimIndent()
    }

    @Test
    fun `should set native properties via attributes block`() = runTest {
        // when
        val input = nodes.input(type = "text") {
            attributes {
                required = true
                maxLength = 20
            }
        }

        // then
        input should {
            have(required)
            have(maxLength == 20)
        }
    }

    @Test
    fun `should create a single Text node when multiple strings are added`() = runTest {
        // when
        val element = nodes.div {
            +"foo"
            +"bar"
            +"baz"
        }

        // then
        element should {
            have(childNodes.length == 1)
            have(firstChild is Text)
            have(element.textContent == "foobarbaz")
        }
    }

    @Test
    fun `should not merge a string into a Text node added by the caller`() = runTest {
        // given
        val counter = document.createTextNode("0")

        // when
        val element = nodes.p {
            +"Clicks: "
            +counter
            +" times"
        }

        // then
        element should {
            have(childNodes.length == 3)
            have(childNodes[1] === counter)
            have(counter.data == "0")
            have((childNodes[2] as Text).data == " times")
            have(textContent == "Clicks: 0 times")
        }
    }

    @Test
    fun `should not merge a string into pre-existing text when appending`() = runTest {
        // given
        val element = nodes.p { +"existing" }
        val existing = element.firstChild as Text

        // when
        element + {
            +" appended"
        }

        // then
        element should {
            have(childNodes.length == 2)
            have(existing.data == "existing")
            have((childNodes[1] as Text).data == " appended")
        }
    }

    @Test
    fun `should replace contents when NodeBuilder is invoked`() = runTest {
        // given
        val builder = nodes
        builder.div("stale")

        // when
        builder {
            div("fresh") {
                +"Hello World"
            }
        }

        // then
        builder.node should {
            have(childNodes.length == 1)
        }
        (builder.node.firstChild as Element).toSemanticEvents().renderHtml() sameAsHtml """
            <div class="fresh">
              Hello World
            </div>
        """.trimIndent()
    }

    @Test
    fun `should accumulate children when NodeBuilder is plused multiple times`() = runTest {
        // given
        val builder = nodes
        builder.div("first")

        // when
        builder + {
            div("second")
        }
        builder + {
            div("third")
        }

        // then
        builder.node should {
            have(childNodes.length == 3)
            have((childNodes[0] as Element).className == "first")
            have((childNodes[1] as Element).className == "second")
            have((childNodes[2] as Element).className == "third")
        }
    }

    @Test
    fun `should add nodes to existing element without clearing`() = runTest {
        // given
        val article = nodes.article {
            h1 { +"Title" }
        }

        // when
        article + {
            section {
                +"content"
            }
        }

        // then
        article.toSemanticEvents().renderHtml() sameAsHtml """
            <article>
              <h1>
                Title
              </h1>
              <section>
                content
              </section>
            </article>
        """.trimIndent()
    }

    @Test
    fun `should build HTML elements directly into a Document node`() = runTest {
        // given
        val doc = document.implementation.createHTMLDocument("")

        // when
        doc {
            html(lang = "en") {
                head {
                    title { +"Hello" }
                }
                body {
                    div("foo") { +"World" }
                }
            }
        }

        // then
        doc should {
            have(childNodes.length == 2) // the doctype and the new <html>
            have(documentElement?.getAttribute("lang") == "en")
            have(documentElement?.ownerDocument === doc)
            have(title == "Hello")
            have(body?.firstElementChild?.className == "foo")
            have(body?.textContent == "World")
        }
    }

    @Test
    fun `should keep the doctype when building into a Document with invoke`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val doctype = doc.doctype
        val staleHtml = doc.documentElement

        // when
        doc {
            html {
                head {}
                body {}
            }
        }

        // then
        assert(doctype != null)
        assert(doc.doctype === doctype)
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === doctype)
        assert(doc.lastChild === doc.documentElement)
        assert(doc.documentElement !== staleHtml)
        assert(staleHtml?.parentNode == null)
    }

    @Test
    fun `should keep the doctype when NodeBuilder of a Document is invoked`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val doctype = doc.doctype
        val staleHtml = doc.documentElement
        val builder = NodeBuilder(doc)

        // when
        builder {
            html {
                head {}
                body {}
            }
        }

        // then
        assert(doctype != null)
        assert(doc.doctype === doctype)
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === doctype)
        assert(doc.lastChild === doc.documentElement)
        assert(doc.documentElement !== staleHtml)
    }

    @Test
    fun `should remove comments of a Document while keeping its doctype when invoked`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val doctype = doc.doctype
        doc.insertBefore(doc.createComment("before"), doctype)
        doc.appendChild(doc.createComment("after"))

        // when
        doc {
            html {}
        }

        // then
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === doctype)
        assert(doc.lastChild === doc.documentElement)
    }

    @Test
    fun `should keep the doctype first when the block appends it again`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val doctype = doc.doctype!!

        // when
        doc {
            +doctype
            html {}
        }

        // then
        assert(doc.doctype === doctype)
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === doctype)
        assert(doc.lastChild === doc.documentElement)
    }

    @Test
    fun `should replace the kept doctype with the one appended in the block`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val oldDoctype = doc.doctype!!
        val newDoctype = doc.implementation.createDocumentType("html", "", "")

        // when
        doc {
            +newDoctype
            html {}
        }

        // then
        assert(doc.doctype === newDoctype)
        assert(oldDoctype.parentNode == null)
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === newDoctype)
        assert(doc.lastChild === doc.documentElement)
    }

    @Test
    fun `should replace the kept doctype when NodeBuilder of a Document is invoked`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val newDoctype = doc.implementation.createDocumentType("html", "", "")
        val builder = NodeBuilder(doc)

        // when
        builder {
            +newDoctype
            html {}
        }

        // then
        assert(doc.doctype === newDoctype)
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === newDoctype)
        assert(doc.lastChild === doc.documentElement)
    }

    @Test
    fun `should keep the doctype when the block building into a Document throws`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val doctype = doc.doctype!!

        // when
        val failure = runCatching {
            doc {
                html {}
                error("boom")
            }
        }

        // then
        assert(failure.exceptionOrNull()?.message == "boom")
        assert(doc.childNodes.length == 2)
        assert(doc.firstChild === doctype)
        assert(doc.lastChild === doc.documentElement)
    }

    @Test
    fun `should build into a Document without a doctype`() {
        // given
        val doc = document.implementation.createDocument(
            namespace = null, qualifiedName = "root", doctype = null
        )

        // when
        doc {
            "page" {}
        }

        // then
        assert(doc.doctype == null)
        assert(doc.childNodes.length == 1)
        assert(doc.documentElement?.tagName == "page")
    }

    @Test
    fun `should build namespaced elements directly into a Document node`() = runTest {
        // given
        val doc = document.implementation.createDocument(null, "")

        // when
        doc {
            svg {
                g("group")
            }
        }

        // then
        doc should {
            have(documentElement?.namespaceURI == "http://www.w3.org/2000/svg")
            have(documentElement?.localName == "svg")
            have(documentElement?.ownerDocument === doc)
            have(documentElement?.firstElementChild?.getAttribute("class") == "group")
        }
    }

    // region Existing template element

    @Test
    fun `should build into the content of an existing template when invoked`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        val result = template {
            tr { td() }
        }

        // then
        assert(result === template)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.querySelector("tr > td") != null)
    }

    @Test
    fun `should replace the content of an existing template when invoked`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val stale = document.createElement("p")
        template.content.appendChild(stale)

        // when
        template {
            span { +"new" }
        }

        // then
        assert(stale.parentNode == null)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.firstChild?.nodeName == "SPAN")
        assert(template.content.textContent == "new")
    }

    @Test
    fun `should append to the content of an existing template with plus`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val existing = document.createElement("p")
        template.content.appendChild(existing)

        // when
        val result = template + {
            tr { td() }
        }

        // then
        assert(result === template)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 2)
        assert(template.content.firstChild === existing)
        assert(template.content.lastChild?.nodeName == "TR")
        assert(template.content.querySelector("tr > td") != null)
    }

    @Test
    fun `should replace the content of a template when its NodeBuilder is invoked`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val stale = document.createElement("p")
        template.content.appendChild(stale)
        val builder = NodeBuilder(template)

        // when
        builder {
            span()
        }

        // then
        assert(stale.parentNode == null)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.firstChild?.nodeName == "SPAN")
    }

    @Test
    fun `should append to the content of a template with plus of its NodeBuilder`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val existing = document.createElement("p")
        template.content.appendChild(existing)
        val builder = NodeBuilder(template)

        // when
        builder + {
            span()
        }

        // then
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 2)
        assert(template.content.firstChild === existing)
        assert(template.content.lastChild?.nodeName == "SPAN")
    }

    @Test
    fun `should mutate the template element itself while building into its content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template + {
            attributes {
                id = "row-template"
            }
            node.className = "rows"
            aria.label = "Row"
            dataset["kind"] = "row"
            hidden = true
            tr()
        }

        // then
        assert(template.id == "row-template")
        assert(template.className == "rows")
        assert(template.getAttribute("aria-label") == "Row")
        assert(template.getAttribute("data-kind") == "row")
        assert(template.hidden)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
    }

    @Test
    fun `should keep the content of a template when only its properties are mutated`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val existing = document.createElement("p")
        template.content.appendChild(existing)

        // when
        template + {
            node.id = "row-template"
        }

        // then
        assert(template.id == "row-template")
        assert(template.content.childNodes.length == 1)
        assert(template.content.firstChild === existing)
    }

    @Test
    fun `should merge consecutive strings into one Text node of the template content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template {
            +"Hello, "
            +"World"
        }

        // then
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.firstChild is Text)
        assert(template.content.textContent == "Hello, World")
    }

    @Test
    fun `should append an existing node to the content of a template`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val paragraph = document.createElement("p")

        // when
        template + {
            +paragraph
        }

        // then
        assert(template.childNodes.length == 0)
        assert(paragraph.parentNode === template.content)
    }

    @Test
    fun `should build into the content of a template created with the generic element builder`() {
        // when
        val template = nodes.element<HTMLTemplateElement>("template", id = "generic") {
            "my-row"("row") {
                +"cell"
            }
        }

        // then
        assert(template.id == "generic")
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.querySelector("my-row.row")?.textContent == "cell")
    }

    @Test
    fun `should create template content elements in the document owning the content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template {
            div {
                +"text"
            }
        }

        // then
        val div = template.content.firstChild
        assert(div?.ownerDocument === template.content.ownerDocument)
        assert(div?.firstChild?.ownerDocument === template.content.ownerDocument)
    }

    @Test
    fun `should build into a template of another document`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val template = doc.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template {
            tr { td() }
        }

        // then
        assert(template.childNodes.length == 0)
        assert(template.content.querySelector("tr > td") != null)
    }

    @Test
    fun `should build into a non-HTML element named template itself`() {
        // given
        val element = document.createElementNS("http://www.w3.org/2000/svg", "template")

        // when
        element {
            g("group")
        }

        // then
        assert(element.childNodes.length == 1)
        assert(element.firstElementChild?.localName == "g")
        assert(element.firstElementChild?.namespaceURI == "http://www.w3.org/2000/svg")
    }

    // endregion

}
