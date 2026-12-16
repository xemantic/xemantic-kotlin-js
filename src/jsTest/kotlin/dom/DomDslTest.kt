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

import org.w3c.dom.HTMLInputElement
import org.w3c.dom.HTMLButtonElement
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
import org.w3c.dom.Document
import org.w3c.dom.Element
import org.w3c.dom.HTMLTemplateElement
import org.w3c.dom.Text
import org.w3c.dom.asList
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
    fun `should create a Text node for every string added`() = runTest {
        // when
        val element = nodes.div {
            +"foo"
            +"bar"
            +"baz"
        }

        // then
        element should {
            have(childNodes.length == 3)
            have((childNodes[0] as Text).data == "foo")
            have((childNodes[1] as Text).data == "bar")
            have((childNodes[2] as Text).data == "baz")
            have(textContent == "foobarbaz")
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

    // region Existing template element: built through its content, explicitly

    @Test
    fun `should build into the content of an existing template through its content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val stale = document.createElement("p")
        template.content.appendChild(stale)

        // when
        val result = template.content {
            tr { td() }
        }

        // then
        assert(result === template.content)
        assert(stale.parentNode == null)
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 1)
        assert(template.content.querySelector("tr > td") != null)
    }

    @Test
    fun `should append to the content of an existing template through its content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()
        val existing = document.createElement("p")
        template.content.appendChild(existing)

        // when
        template.content + {
            tr { td() }
        }

        // then
        assert(template.childNodes.length == 0)
        assert(template.content.childNodes.length == 2)
        assert(template.content.firstChild === existing)
        assert(template.content.lastChild?.nodeName == "TR")
    }

    @Test
    fun `should create template content elements in the document owning the content`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template.content {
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
    fun `should build into an existing template element itself like into any other element`() {
        // given
        val template = document.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template {
            span()
        }
        template + {
            node.id = "row-template"
            span()
        }

        // then
        assert(template.id == "row-template")
        assert(template.childNodes.length == 2)
        assert(template.content.childNodes.length == 0)
    }

    @Test
    fun `should build into a template created with the generic element builder itself`() {
        // when
        val template = nodes.element<HTMLTemplateElement>("template", id = "generic") {
            "my-row"("row") {
                +"cell"
            }
        }

        // then
        assert(template.id == "generic")
        assert(template.childNodes.length == 1)
        assert(template.content.childNodes.length == 0)
    }

    // endregion

    // region Template content outside an HTML document: HTML elements nevertheless (#37)

    @Test
    fun `should append HTML elements to the template content of an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()
        // the premise of the issue: the document owning the content is a plain XML document,
        // unlike the XHTML document of the template itself
        assert(doc.createElement("div").namespaceURI == HTML_NAMESPACE)
        assert(template.content.ownerDocument !== doc)
        assert(template.content.ownerDocument!!.createElement("div").namespaceURI == null)

        // when
        template.content + {
            div("outer") {
                span {
                    +"x"
                }
            }
        }

        // then
        val div = template.content.firstChild.unsafeCast<Element>()
        val span = div.firstChild.unsafeCast<Element>()
        assert(div.namespaceURI == HTML_NAMESPACE)
        assert(div.localName == "div")
        assert(div.className == "outer")
        assert(span.namespaceURI == HTML_NAMESPACE)
        assert(span.localName == "span")
        assert(span.textContent == "x")
        assert(div.ownerDocument === template.content.ownerDocument)
        assert(span.ownerDocument === template.content.ownerDocument)
    }

    @Test
    fun `should replace the template content of an XHTML document with HTML elements`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()
        template.content.appendChild(doc.createElement("p"))

        // when
        template.content {
            "my-row"("row", "first") {
                td()
            }
        }

        // then
        assert(template.content.childNodes.length == 1)
        val row = template.content.firstChild.unsafeCast<Element>()
        assert(row.namespaceURI == HTML_NAMESPACE)
        assert(row.localName == "my-row")
        assert(row.className == "row")
        assert(row.id == "first")
        assert(row.firstChild.unsafeCast<Element>().namespaceURI == HTML_NAMESPACE)
    }

    @Test
    fun `should keep the case of an element name in the template content of an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()

        // when
        template.content + {
            "DIV" {}
        }
        doc.documentElement!! + {
            "DIV" {}
        }

        // then
        val inContent = template.content.firstChild.unsafeCast<Element>()
        val inDocument = doc.documentElement!!.firstChild.unsafeCast<Element>()
        assert(inContent.namespaceURI == HTML_NAMESPACE)
        assert(inDocument.namespaceURI == HTML_NAMESPACE)
        assert(inContent.localName == "DIV")
        assert(inDocument.localName == "DIV")
    }

    @Test
    fun `should take a name with a colon as the local name in the template content of an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()

        // when
        template.content + {
            "my:component"("bar", id = "component-1") {
                div()
            }
        }
        doc.documentElement!! + {
            "my:component" {}
        }

        // then
        val inContent = template.content.firstChild.unsafeCast<Element>()
        val inDocument = doc.documentElement!!.firstChild.unsafeCast<Element>()
        // the document does not parse the name as a qualified one, and neither must the content
        assert(inDocument.namespaceURI == HTML_NAMESPACE)
        assert(inDocument.prefix == null)
        assert(inDocument.localName == "my:component")
        assert(inContent.namespaceURI == HTML_NAMESPACE)
        assert(inContent.prefix == null)
        assert(inContent.localName == "my:component")
        assert(inContent.tagName == inDocument.tagName)
        assert(inContent.className == "bar")
        assert(inContent.id == "component-1")
        assert(inContent.firstChild.unsafeCast<Element>().namespaceURI == HTML_NAMESPACE)
    }

    @Test
    fun `should build names no qualified name can have into the template content of an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()

        // when
        // as qualified names of the HTML namespace the first two are a NamespaceError,
        // and the last one an InvalidCharacterError
        template.content + {
            "xml:data" {}
            "xmlns" {}
            ":a" {}
        }

        // then
        val elements = template.content.childNodes.asList().map { it.unsafeCast<Element>() }
        assert(elements.map { it.localName } == listOf("xml:data", "xmlns", ":a"))
        assert(elements.all { it.namespaceURI == HTML_NAMESPACE })
        assert(elements.all { it.prefix == null })
    }

    @Test
    fun `should build an element owned by the document of the template content in an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()
        var ownerInBlock: Document? = null

        // when
        template.content + {
            div {
                ownerInBlock = node.ownerDocument
            }
        }

        // then
        assert(ownerInBlock === template.content.ownerDocument)
    }

    @Test
    fun `should build namespaced elements into the template content of an XHTML document`() {
        // given
        val doc = document.implementation.createDocument(HTML_NAMESPACE, "html", null)
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()

        // when
        template.content + {
            svg {
                g("group")
            }
        }

        // then
        val svg = template.content.firstChild.unsafeCast<Element>()
        assert(svg.namespaceURI == "http://www.w3.org/2000/svg")
        assert(svg.firstChild.unsafeCast<Element>().namespaceURI == "http://www.w3.org/2000/svg")
    }

    @Test
    fun `should not change the elements of template content in an HTML document`() {
        // given
        val doc = document.implementation.createHTMLDocument("")
        val template = doc.createElement("template").unsafeCast<HTMLTemplateElement>()

        // when
        template.content + {
            "DIV" {
                span()
            }
        }

        // then
        val div = template.content.firstChild.unsafeCast<Element>()
        assert(div.namespaceURI == HTML_NAMESPACE)
        assert(div.localName == "div") // lowercased by createElement of an HTML document
        assert(div.tagName == "DIV")
        assert(div.ownerDocument === template.content.ownerDocument)
        assert(div.firstChild.unsafeCast<Element>().namespaceURI == HTML_NAMESPACE)
    }

    @Test
    fun `should keep building elements in no namespace in an XML document`() {
        // given
        val doc = document.implementation.createDocument(
            namespace = null, qualifiedName = "root", doctype = null
        )
        val fragment = doc.createDocumentFragment()

        // when
        doc.documentElement!! + {
            "item" {
                "name" {}
            }
        }
        fragment + {
            "item" {}
        }

        // then
        val item = doc.documentElement!!.firstChild.unsafeCast<Element>()
        assert(item.namespaceURI == null)
        assert(item.firstChild.unsafeCast<Element>().namespaceURI == null)
        assert(fragment.firstChild.unsafeCast<Element>().namespaceURI == null)
    }

    @Test
    fun `should build HTML elements into the template content of an XML document`() {
        // given
        val doc = document.implementation.createDocument(
            namespace = null, qualifiedName = "root", doctype = null
        )
        val template = doc.createElementNS(
            HTML_NAMESPACE, "template"
        ).unsafeCast<HTMLTemplateElement>()

        // when
        template.content + {
            div()
        }

        // then
        assert(template.content.firstChild.unsafeCast<Element>().namespaceURI == HTML_NAMESPACE)
    }

    // endregion

    // region Contracts: a block is called in place, exactly once

    @Test
    fun `should initialize a val in the block of a tag function`() {
        // when
        val input: HTMLInputElement
        val button: HTMLButtonElement
        nodes.form {
            div {
                input = input(type = "text")
            }
            button = button { +"Submit" }
        }

        // then
        assert(input.type == "text")
        assert(button.textContent == "Submit")
    }

    @Test
    fun `should initialize a val in the block of a custom and an SVG element`() {
        // when
        val custom: Element
        val group: Element
        nodes.div {
            "my-component" {
                custom = node
            }
            svg {
                group = g("group")
            }
        }

        // then
        assert(custom.localName == "my-component")
        assert(group.namespaceURI == "http://www.w3.org/2000/svg")
    }

    // not `plus`: the compiler does not allow a contract for that operator
    @Test
    fun `should initialize a val in the block of invoke`() {
        // given
        val element = document.createElement("div")

        // when
        val first: Element
        val second: Element
        element {
            first = div("first")
            this {
                second = div("second")
            }
        }

        // then
        assert(first.className == "first")
        assert(element.firstElementChild === second)
    }

    @Test
    fun `should initialize a val in the attributes block`() {
        // when
        val type: String
        nodes.input(type = "email") {
            attributes {
                type = this.type
            }
        }

        // then
        assert(type == "email")
    }

    // endregion

}

private const val HTML_NAMESPACE = "http://www.w3.org/1999/xhtml"
