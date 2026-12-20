# xemantic-kotlin-js

Kotlin Multiplatform library providing type-safe DSL for constructing HTML5 and SVG DOM trees, along with reactive web utilities, targeting JavaScript and WebAssembly runtimes.

[<img alt="Maven Central Version" src="https://img.shields.io/maven-central/v/com.xemantic.kotlin/xemantic-kotlin-js">](https://central.sonatype.com/artifact/com.xemantic.kotlin/xemantic-kotlin-js)
[<img alt="GitHub Release Date" src="https://img.shields.io/github/release-date/xemantic/xemantic-kotlin-js">](https://github.com/xemantic/xemantic-kotlin-js/releases)
[<img alt="license" src="https://img.shields.io/github/license/xemantic/xemantic-kotlin-js?color=blue">](https://github.com/xemantic/xemantic-kotlin-js/blob/main/LICENSE)

[<img alt="GitHub Actions Workflow Status" src="https://img.shields.io/github/actions/workflow/status/xemantic/xemantic-kotlin-js/build-main.yml">](https://github.com/xemantic/xemantic-kotlin-js/actions/workflows/build-main.yml)
[<img alt="GitHub branch check runs" src="https://img.shields.io/github/check-runs/xemantic/xemantic-kotlin-js/main">](https://github.com/xemantic/xemantic-kotlin-js/actions/workflows/build-main.yml)
[<img alt="GitHub commits since latest release" src="https://img.shields.io/github/commits-since/xemantic/xemantic-kotlin-js/latest">](https://github.com/xemantic/xemantic-kotlin-js/commits/main/)
[<img alt="GitHub last commit" src="https://img.shields.io/github/last-commit/xemantic/xemantic-kotlin-js">](https://github.com/xemantic/xemantic-kotlin-js/commits/main/)

[<img alt="GitHub contributors" src="https://img.shields.io/github/contributors/xemantic/xemantic-kotlin-js">](https://github.com/xemantic/xemantic-kotlin-js/graphs/contributors)
[<img alt="GitHub commit activity" src="https://img.shields.io/github/commit-activity/t/xemantic/xemantic-kotlin-js">](https://github.com/xemantic/xemantic-kotlin-js/commits/main/)
[<img alt="GitHub code size in bytes" src="https://img.shields.io/github/languages/code-size/xemantic/xemantic-kotlin-js">]()
[<img alt="GitHub Created At" src="https://img.shields.io/github/created-at/xemantic/xemantic-kotlin-js">](https://github.com/xemantic/xemantic-kotlin-js/commits)
[<img alt="kotlin version" src="https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2Fxemantic%2Fxemantic-kotlin-js%2Fmain%2Fgradle%2Flibs.versions.toml&query=versions.kotlin&label=kotlin">](https://kotlinlang.org/docs/releases.html)
[<img alt="discord users online" src="https://img.shields.io/discord/811561179280965673">](https://discord.gg/vQktqqN2Vn)
[![Bluesky](https://img.shields.io/badge/Bluesky-0285FF?logo=bluesky&logoColor=fff)](https://bsky.app/profile/xemantic.com)

## Why?

A general set of JavaScript utilities for Kotlin/JS and Kotlin/WASM, including idiomatic Kotlin extensions
for JavaScript collections (`JsArray`, `JsMap`, `JsSet`), plain JS objects, DOM utilities,
and a DOM tree builder DSL.

## Usage

In `build.gradle.kts` add:

```kotlin
dependencies {
    implementation("com.xemantic.kotlin:xemantic-kotlin-js:0.1")
}
```

### Smaller bundles: the recommended application setup

By default Kotlin/JS compiles to ES5, one CommonJS-style module per library.
An application built with the DOM DSL gets a much smaller production bundle
when its `build.gradle.kts` asks for modern JavaScript instead:

```kotlin
kotlin {
    js {
        browser()
        binaries.executable()
        compilerOptions {
            target = "es2020"
            freeCompilerArgs.add("-Xir-generate-inline-anonymous-functions")
        }
    }
}
```

The settings belong to the application, not to this library:
the JavaScript of all its dependencies is generated when the executable is linked.

Starting with ES2015 the compiler emits ES modules, classes and arrow functions,
so webpack can minify across the module boundaries,
for example inlining an element builder into the place where it is called,
or erasing a builder which is a value class, like `aria` and `dataset`.
This is the big step, measured on production bundles made by `jsBrowserProductionWebpack`:

| Application                                            | ES5 (default)      | ES2015             | Recommended setup  |
|--------------------------------------------------------|--------------------|--------------------|--------------------|
| a login form and a toolbar made with the DSL           | 6.5 kB (2.3 kB gz) | 3.9 kB (1.6 kB gz) | 3.8 kB (1.5 kB gz) |
| the [xemantic-ui](https://github.com/xemantic/xemantic-ui) demo, with coroutines and a Markdown parser | 657 kB (169 kB gz) | 425 kB (134 kB gz) | 418 kB (132 kB gz) |

The two other settings of the recommended setup add to it, measured against ES2015:

| Setting                                                 | The login form and toolbar | The xemantic-ui demo   |
|---------------------------------------------------------|----------------------------|------------------------|
| `target = "es2020"`                                     | no change                  | 1.2% smaller (0.9% gz) |
| `-Xir-generate-inline-anonymous-functions`              | 2.4% smaller (2.5% gz)     | 0.6% smaller (0.4% gz) |
| both                                                    | 2.4% smaller (2.5% gz)     | 1.8% smaller (1.4% gz) |

- With `es2020` a `Long` is compiled to a native `bigint` instead of an object of the standard library
  (the same as the `-Xes-long-as-bigint` compiler argument),
  so it only pays off in an application using `Long`, for example through coroutines or time.
  It also changes what JavaScript code sees when it is handed a `Long`.
- `-Xir-generate-inline-anonymous-functions` is experimental.
  A lambda stays where it is passed, instead of becoming a named function of the module,
  and every block of the DSL is such a lambda.

An application which has to stay on ES5 gets most of the cross-module minification back
with `kotlin.js.ir.output.granularity=whole-program` in its `gradle.properties`,
which makes the compiler emit a single module:
the login form and toolbar got 20% smaller (16% gzipped).
With ES2015 and later it is not worth it:
the login form and toolbar got 3% bigger, and the demo 0.5% smaller gzipped only.

> [!NOTE]
> An ES module has no `require`.
> A script asking webpack for a style sheet with `require("./css/app.css")`
> fails at runtime with `require is not defined` once compiled to ES2015.
> Import it as a module instead, and refer to it, as an import nothing refers to is not generated:
>
> ```kotlin
> @JsModule("./css/app.css")
> private external object StyleSheets
>
> fun main() {
>     StyleSheets
>     // ...
> }
> ```
>
> It has to be an `external object`, which becomes `import * as`:
> an `external val` becomes a default import, which a style sheet does not have, so webpack fails.

## Features

### `globalThis` access

The [`globalThis`](src/jsMain/kotlin/JsGlobal.kt) property provides access to the JavaScript
[`globalThis`](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Global_Objects/globalThis)
object as a `dynamic` value:

```kotlin
val value = globalThis.someGlobalProperty
globalThis.myFlag = true
```

### `JsObject`

The [`JsObject`](src/jsMain/kotlin/JsObjects.kt) external interface represents a plain JavaScript
object (`{}`), with operator extensions for bracket access:

```kotlin
val obj = JsObject()
obj["name"] = "Alice"
obj["age"] = 30
val name: String = obj["name"]  // "Alice"

obj.isEmpty()       // false
obj.isNotEmpty()    // true
obj.isNullOrEmpty() // false
```

### JS Collections

Kotlin's experimental `JsArray`, `JsMap`, and `JsSet` types lack many common operations.
This library adds idiomatic Kotlin extensions for all three.

#### [`JsArray`](src/jsMain/kotlin/collections/JsArrays.kt)

```kotlin
val array = jsArrayOf(1, 2, 3)
array.length              // 3
array[0]                  // 1
array[1] = 10             // indexed set
array += 4                // push via += operator
array.push(5)             // push
array.map { it * 2 }      // JsArray(2, 20, 6, 8, 10)
array.join(", ")          // "1, 10, 3, 4, 5"
array.isEmpty()           // false
```

#### [`JsMap`](src/jsMain/kotlin/collections/JsMaps.kt)

```kotlin
val map = JsMap<String, Int>()
map["x"] = 1
map["y"] = 2
map["x"]           // 1
map.size            // 2
map.isEmpty()       // false
```

#### [`JsSet`](src/jsMain/kotlin/collections/JsSets.kt)

```kotlin
val set = jsSetOf("a", "b", "c")
"a" in set          // true (contains operator)
"z" in set          // false
set.size            // 3
set.isEmpty()       // false
```

#### [`ItemArrayLike.forEach`](src/jsMain/kotlin/collections/ItemArrayLikes.kt)

The `forEach` extension on `ItemArrayLike<T>` enables
iteration over DOM collections like `NamedNodeMap` and `NodeList`:

```kotlin
element.attributes.forEach { attr ->
    println("${attr.name}=${attr.value}")
}
element.childNodes.forEach { node ->
    println(node.nodeName)
}
```

### Events

[`listen`](src/jsMain/kotlin/event/EventTargets.kt) adds a typed listener to any `EventTarget`,
and returns an `AutoCloseable` removing it:

```kotlin
val listening = form.listen<Event>("submit") { event ->
    event.preventDefault()
}
listening.close() // when no longer interested
```

[`events`](src/jsMain/kotlin/event/EventTargets.kt) gives the same events as a cold `Flow`,
listening only while collected:

```kotlin
button.events<MouseEvent>("click")
    .onEach { viewModel.submit() }
    .launchIn(scope)
```

The most common event types have typed shortcuts: `clicks`, `doubleClicks`, `inputs`, `changes`,
`keyDowns`, `keyUps`, `pointerDowns`, `pointerMoves`, `pointerUps`, `focuses`, `blurs`, `scrolls`,
and `resizes`:

```kotlin
input.inputs
    .map { input.value }
    .debounce(300.milliseconds)
    .collect { viewModel.search(it) }

window.pointerMoves
    .conflate() // only the latest position matters
    .collect { render(it.clientX, it.clientY) }
```

The target is listened to once the collector has started. In a `pageScope()` that is by the time
`launchIn` or `launch` returns, if called from outside any coroutine. In a scope of a dispatcher
which is not immediate, like `MainScope()`, or when launched from inside a coroutine, the collector
starts later, and an event dispatched right after launching, like with `focus()` or `click()`, is lost.

No event is lost when the collector is slow, as the events are buffered without a limit.
A collector receives an event after its dispatch is over, which is too late for `preventDefault()`
or `stopPropagation()` — use `listen` for these.

An element built with the DOM DSL takes the handlers of the most common events
[directly in its block](src/jsMain/kotlin/dom/event/Events.kt):
`onClick`, `onInput`, `onChange`, `onSubmit`, `onKeyDown`, `onKeyUp`, `onFocus`, and `onBlur`:

```kotlin
textarea {
    onKeyDown {
        if (it.key == "Enter" && !it.shiftKey) {
            it.preventDefault()
            viewModel.send(node.value)
        }
    }
}
```

Each of them sets the matching `on…` property of the element,
so an element has one handler of a kind, and setting it again replaces the previous one.
Any other event is handled through the `node` of the block,
with `node.listen`, a flow like `node.pointerMoves`, or a property like `node.onscroll`.
So is any event of a shadow root, a document fragment or a document:
only an HTML or an SVG element has the `on…` properties, so the handlers are available in the block of an element only.
In a `body { }` block `onFocus` and `onBlur` handle the focus of the window, not of the body,
as the browser reflects these two properties of a body element on the window.

[`keyDown`](src/jsMain/kotlin/dom/event/Events.kt) presses a key on an element, as `click()` clicks it,
which a test of a keyboard handler needs:

```kotlin
val event = button.keyDown("Enter")
assert(event.defaultPrevented)
```

## MVVM Example

The test suite includes a full [MVVM (Model-View-ViewModel)](https://en.wikipedia.org/wiki/Model%E2%80%93view%E2%80%93viewmodel) example demonstrating how to structure a Kotlin multiplatform application with a clear separation between platform-independent logic and browser-specific view code.

### Why split `commonTest` and `jsTest`?

The ViewModel and service interfaces live in `commonTest`, while the View lives in `jsTest`. This split is intentional:

- **`commonTest`** - The [`LoginViewModel`](src/commonTest/kotlin/test/mvvm/LoginViewModel.kt), service interfaces ([`Authenticator`](src/commonTest/kotlin/test/mvvm/Services.kt), [`Navigator`](src/commonTest/kotlin/test/mvvm/Services.kt)), and all [ViewModel tests](src/commonTest/kotlin/test/mvvm/MvvmTest.kt) are pure Kotlin with no DOM dependency. They can run on any platform (JVM, Native, JS, WASM), enabling fast feedback loops during development (e.g., running tests on JVM without a browser).
- **`jsTest`** - The [`LoginView`](src/jsTest/kotlin/test/mvvm/LoginView.kt) uses the DOM DSL to build the actual HTML tree and bind it to the ViewModel. It can only run in a browser environment.

This separation means the bulk of your business logic and its tests remain portable and fast to execute, while only the thin view layer requires a browser.

### [Service interfaces](src/commonTest/kotlin/test/mvvm/Services.kt) (`commonTest`)

```kotlin
interface Authenticator {
    suspend fun authenticate(username: String, password: String): Boolean
}

interface Navigator {
    fun goTo(location: String)
}
```

### [ViewModel](src/commonTest/kotlin/test/mvvm/LoginViewModel.kt) (`commonTest`)

The [`LoginViewModel`](src/commonTest/kotlin/test/mvvm/LoginViewModel.kt) exposes reactive state via `StateFlow` and delegates side effects to injected services. The `CoroutineDispatcher` is injected to decouple the ViewModel from any specific threading model:

| Platform                | Dispatcher                                  | Why                                                                                |
|-------------------------|---------------------------------------------|------------------------------------------------------------------------------------|
| **Kotlin/JS & WASM**    | `Dispatchers.Default` or `Dispatchers.Main` | JavaScript is single-threaded — both map to the same event-loop dispatcher.        |
| **Android**             | `Dispatchers.Main` (or `.immediate`)        | `StateFlow` updates must be emitted on the UI thread to safely drive view updates. |
| **iOS (Kotlin/Native)** | `Dispatchers.Main`                          | Maps to the main dispatch queue, same reasoning as Android.                        |
| **Tests**               | `UnconfinedTestDispatcher`                  | Executes coroutines eagerly and deterministically, without a real event loop.      |

```kotlin
class LoginViewModel(
    dispatcher: CoroutineDispatcher,
    private val authenticator: Authenticator,
    private val navigator: Navigator
) {
    val submitEnabled: StateFlow<Boolean>
        field = MutableStateFlow(false)

    val error: StateFlow<String?>
        field = MutableStateFlow<String?>(null)

    val loading: StateFlow<Boolean>
        field = MutableStateFlow(false)

    fun onUsernameChanged(username: String) { /* ... */ }
    fun onPasswordChanged(password: String) { /* ... */ }
    fun onSubmit() { /* launches coroutine to authenticate */ }
    fun onCleared() { scope.cancel() }
}
```

### [ViewModel tests](src/commonTest/kotlin/test/mvvm/MvvmTest.kt) (`commonTest`)

Tests use [Mokkery](https://mokkery.dev/) for mocking and `kotlinx-coroutines-test` for deterministic coroutine execution. No browser needed:

```kotlin
@Test
fun `should log in on successful authentication`() = runTest {
    // given
    val dispatcher = UnconfinedTestDispatcher(testScheduler)
    val authenticator = mock<Authenticator> {
        everySuspend { authenticate("foo", "bar") } returns true
    }
    val navigator = mock<Navigator>(MockMode.autoUnit)
    viewModel = LoginViewModel(dispatcher, authenticator, navigator)

    // when
    viewModel.onUsernameChanged("foo")
    viewModel.onPasswordChanged("bar")
    viewModel.onSubmit()

    // then
    viewModel should {
        have(!submitEnabled.value)
        have(!loading.value)
    }
    verifySuspend(VerifyMode.exhaustiveOrder) {
        authenticator.authenticate("foo", "bar")
        navigator.goTo("Home")
    }
}
```

### [View](src/jsTest/kotlin/test/mvvm/LoginView.kt) (`jsTest`)

The `LoginView` uses the DOM DSL to build HTML and binds ViewModel state flows directly to DOM properties:

```kotlin
fun loginView(viewModel: LoginViewModel) = nodes.form("app-login") {
    aria.label = "Login"
    onSubmit { it.preventDefault() }
    div("field label border round prefix") {
        icon("mail")
        input("large border", name = "username", type = "text") {
            aria.label = "Username"
            onInput { viewModel.onUsernameChanged(node.value) }
        }
        label { +"Username" }
    }
    // ...
    nav("no-space") {
        button("large", type = "submit") {
            aria.label = "Submit"
            onClick { viewModel.onSubmit() }
            viewModel.submitEnabled.onEach { enabled ->
                node.disabled = !enabled
            }.launchIn(viewModel.scope)
            +"Submit"
        }
    }
}
```

The view function returns a DOM node that can be appended to the document. ViewModel `StateFlow`s are collected with `onEach { ... }.launchIn(viewModel.scope)` to reactively update DOM properties like `disabled` and `hidden`.

Every builder block is called in place, exactly once, which the compiler knows through a Kotlin contract.
A `val` can therefore be initialized inside a block,
for example to hand one element to the event handler of another, without `lateinit var`:

```kotlin
val username: HTMLInputElement
nodes.form {
    username = input(name = "username", type = "text")
    button(type = "submit") {
        onClick { viewModel.onUsernameChanged(username.value) }
        +"Submit"
    }
}
```

This holds for the tag functions, `element`, `attributes { }` and `node { }` (`invoke`),
but not for `node + { }`, as Kotlin does not allow a contract for the `plus` operator.

## Development

See [DEVELOPMENT.md](DEVELOPMENT.md) for maintenance notes — updating the gradle wrapper and the
project dependencies.
