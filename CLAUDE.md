# CLAUDE.md

This file captures only what cannot be inferred from the codebase itself.

## Rules for editing this file

Both developers and AI agents are expected to add entries as they encounter surprises.

- **Add an entry** when you encounter something unexpected: a build quirk, a non-obvious constraint, a dependency gotcha, or any behavior that would surprise the next agent or developer.
- **Add an entry** when a developer flags an anti-pattern produced by AI — describe the anti-pattern and the preferred alternative.
- **Do not** add codebase overviews, directory listings, or anything discoverable by reading the source.
- Keep entries concise: the lesson and its non-obvious *why*, grouped under a heading if a theme emerges.
  Name a symbol or test as a pointer, but don't restate what its source comment already says.

## Conventions

### Markdown authoring

Markdown files use [semantic line breaks](https://sembr.org/):
break a line after a sentence,
and optionally at clause boundaries within a long sentence,
so that diffs stay meaningful and reviewable.

There is no column width limit —
never reflow or hard-wrap a paragraph to fit some character count.
Modern editors soft-wrap Markdown visually,
see [DEVELOPMENT.md](DEVELOPMENT.md#markdown-soft-wrapping-in-the-ide) for how to enable it.

### Kotlin Multiplatform

- Code in `commonMain` ships to JVM, JS, Wasm and Native, so it must never reach for `java.*`, `javax.*` or any other JVM-only type (`java.util.ArrayDeque`, `File`, `Thread`, `System.currentTimeMillis`, …), even when dev runs default to `jvmTest`.
  Use the Kotlin stdlib equivalents (`kotlin.collections.ArrayDeque`, `kotlin.time.TimeSource`, `kotlinx.coroutines`), and isolate a genuinely JVM-only API behind `expect`/`actual`.
- `MutableMap.putIfAbsent` is JVM-only and not in the common stdlib.
  For "put only if the key is absent" use `getOrPutIfMissing(key) { value }` (Kotlin 2.4, `@ExperimentalStdlibApi`), not `getOrPut` — `getOrPut` also recomputes when the stored value is `null`, conflating "missing" with "null" ([KEEP-0457](https://github.com/Kotlin/KEEP/blob/main/proposals/stdlib/KEEP-0457-alternative-behavior-for-map-getOrElse.md)).
- Place `@OptIn(...)` at the narrowest scope — on the statement or expression using the experimental API, not on the enclosing function.
  Annotating the whole function silently opts every other call in its body into the same API, hiding future accidental usages.
- A backtick-quoted identifier (e.g. a test name) must not contain CR, LF, or any of ``` ` \ < > [ ] / . : ; * ? " | , # ( ) & ~ @ $ { } ```.
  The JVM accepts most of them, but Native and JS reject them with `Name contains illegal characters: …`, so the strict rules govern — keep to alphanumerics, `_`, `-`, space and `!`.

### Tests

- **Write the failing test first.**
  For any newly found bug, edge case or use case, add a test that reproduces it *before* touching the implementation, watch it fail, then make it pass.
  Add it at the narrowest level that exercises the behavior — an end-to-end test can pass while the bug hides in an untested combination.
  Scratch tests used to probe behavior are fine, but replace them with a named regression test before finishing.
- Tests keep the `// given`, `// when`, `// then` comment structure — AI agents tend to omit it.
  In a functional-style test where the setup is inlined into the action, `// given` may be omitted, but `// when` and `// then` stay.
- Assert a boolean expression with `assert(expr)` from `com.xemantic.kotlin.test` — it is power-assert-instrumented in `build.gradle.kts`, so a failure prints every subvalue of the expression.
  Do not fall back to `assertEquals` / `assertTrue` / `assertNotNull` from `kotlin.test`, which discard that information.
- Never assert on wall-clock time (a ratio or a bound) in `commonTest`: it runs on every target under whatever CI load there is, and fails with no code change.
  To guard against, say, quadratic backtracking, feed an input large enough that the regression hangs for minutes while the correct code takes milliseconds.

### Working with AI agents

- In Claude Code "auto mode", never commit on your own — leave the changes in the working tree so the developer can review the diff first, and commit only when explicitly asked.
- The copyright year range (e.g. 2025-2026) is applied on autosave — a new file uses only the current year.

## Known gotchas

- After upgrading the Gradle wrapper, `jvmTest` may fail with `NoSuchFileException: build/test-results/jvmTest/binary/in-progress-results-generic.bin`, because the results of the previous Gradle version are stale — delete `build/test-results` (or run `clean`) and retry.
- Dependabot alerts on `kotlin-js-store/yarn.lock` and `kotlin-js-store/wasm/yarn.lock` concern only the Kotlin/JS test tooling (mocha, karma, webpack),
  none of which ships in the published artifacts —
  dismiss them on GitHub as "vulnerable code is not actually used" instead of forcing versions via yarn resolutions,
  which pins majors the tooling never declared support for.
- The `Reporter option 'alsoWithHtml' has no effect` warning printed by JS/Wasm test tasks
  comes from JetBrains' own `kotlin-web-helpers` npm package ([kotlin-web-helpers#11](https://github.com/Kotlin/kotlin-web-helpers/issues/11)) —
  nothing in this build causes it and there is no knob to suppress it, so leave it alone.
- After a fresh Gradle daemon starts, the first build reports `configuration cache cannot be reused because file '.../caches/jreleaser/jreleaser/<version>/marker.txt' has changed` —
  the JReleaser plugin bumps a banner counter in that file behind Gradle's back on every configuration,
  so the cache is invalidated once per daemon lifetime and reused normally afterwards; it is harmless.
- `versionCatalogUpdate` reports `invocation of 'Task.project' at execution time is unsupported with the configuration cache` and discards the cache entry —
  the version-catalog-update plugin is not configuration-cache compatible yet; the task still updates `libs.versions.toml` correctly, so ignore the warning.
- ABI validation uses the Kotlin Gradle plugin's built-in `abiValidation()`, not the standalone binary-compatibility-validator plugin, so `apiDump` / `apiCheck` do not exist —
  after an intended public API change run `./gradlew updateKotlinAbi`, which rewrites both `api/*.api` (JVM) and `api/*.klib.api` (all non-JVM targets); `check` runs `checkKotlinAbi`.
  Run `updateKotlinAbi` in its own Gradle invocation — combined with `check` / `checkKotlinAbi` it fails with an "implicit dependency" validation error.

- The Gradle configuration cache is enabled (`gradle.properties`), so a task action (`doLast { … }`) must not call a function declared in the build script — the script object is not serializable.
  Inline the logic or move the helper into `buildSrc` / an included build, and register tasks with `tasks.register(...)` rather than the `by tasks.registering` delegate.
- A `Regex` used with `matches()` in `commonMain` must be explicitly anchored (`^(?:a|b)$`) when it contains a top-level alternation:
  Kotlin/JS resolves `matches` through the leftmost match, so the first branch wins on a prefix and the whole-input check fails (`0x1F` matched `[0-9]+|0x[0-9a-fA-F]+` as `0`) — the JVM backtracks across the branches and never shows it,
  so a JVM-only test run is not enough evidence for a regex change.
- A `commonMain` `Regex` applied to untrusted input must not repeat a group (`(?:_?[0-9])*`):
  `java.util.regex` matches each repetition one stack frame deeper, so a few thousand repetitions throw `StackOverflowError` — an `Error` nothing catches.
  Repeat a character class instead (`[0-9_]*`) and check what the group expressed by hand.

### Testing

- `runTest { }` is required only when the test body actually calls a `suspend` function — otherwise use a plain `@Test fun`. In this project, `Flow<SemanticEvent>.render()` (from `com.xemantic.markanywhere.render`) and `should { }` from `com.xemantic.kotlin.test.coroutines` are suspend; `should { }` from `com.xemantic.kotlin.test` (non-coroutines) is not.

- A flow from `EventTarget.events()` listens only once collected, and a collector launched on the `runTest` dispatcher has not started when the test dispatches its events — launch it with `Dispatchers.Unconfined` (see `collecting` in `EventTargetsTest`).

### DOM DSL semantics

- `invoke` REPLACES (clears the node, then builds); `plus` APPENDS (just builds). This applies symmetrically to both the `Node.invoke` / `Node.plus` extensions and to `NodeBuilder.invoke` / `NodeBuilder.plus`. Use `+ { }` to mutate properties (e.g. `element + { hidden = false }`) — calling `element { hidden = false }` would also clear all children.
  The one exception to "clears": a `Document` keeps its `DocumentType` child,
  otherwise a rebuilt page would silently switch to quirks mode.
  The doctype is detached with everything else and put back only after the block (`restoreDoctype`), not left in place —
  a kept doctype makes `+doctype` in the block throw `HierarchyRequestError` (one doctype per document, and none may be appended after the root element).

- The `@DomDsl` on the receiver type of the `attributes { }` block (`(@DomDsl T).() -> Unit`) is a deliberate restriction, not a bug fix ([#34](https://github.com/xemantic/xemantic-kotlin-js/issues/34)):
  without it a builder call in the block acted on the builder of the very element being configured, the right target.
  It costs nothing at runtime — no scope object, and the ABI dump does not change —
  so do not replace it with a wrapper class.
  `DomDsl` lists Kotlin's default annotation targets plus `AnnotationTarget.TYPE`: `TYPE` is what allows the type usage,
  and the rest keeps a consumer's `@DomDsl fun …` compiling, which a narrower `@Target` breaks.
  No test can guard either, as "must not compile" is not expressible here: after touching them, check with a scratch snippet.

- The `on…` handler functions (`onClick`, `onBlur`, …) take `NodeBuilder<out Element>`, not `NodeBuilder<*>`, on purpose:
  they set an `on…` property, which a `ShadowRoot` and a `DocumentFragment` do not have,
  so there the assignment only created an expando property and the handler was silently never called.
  No test can guard it ("must not compile"): after touching the receivers, check with a scratch snippet.
  An element in no namespace still compiles and stays silent, and `onFocus` / `onBlur` of a `body` land on the window
  (the browser reflects `onfocus` / `onblur` of a body element there) —
  both are documented and pinned by tests in `EventsTest` rather than special-cased,
  as a condition in an inline handler function is copied to every call site.

- `NodeBuilder` is a `value class`, so it must stay stateless: its only field is the `node`.
  Two features were removed to get there, and should not come back as builder state:
  consecutive `+"text"` are not merged (every string is a `Text` node of its own, streamed text is consolidated by its producer - [markanywhere#258](https://github.com/xemantic/markanywhere/issues/258)),
  and a `<template>` is not detected (`template { }` builds into its `content`, an existing one is built with `template.content { }`) -
  the detection ran for every element built.
  It pays off only because the thin inline wrappers never pass the builder through a function type, where a value class is boxed:
  with the earlier non-inline tag functions the same change made a consumer 17% bigger.
  Measured against the regular class: a small DSL-only app 14% smaller on ES2015 and later (5% on ES5), the xemantic-ui demo 0.3%.

- The content of a `<template>` in an XHTML document is owned by an inert, plain XML document, whose `createElement` yields elements in no namespace ([#37](https://github.com/xemantic/xemantic-kotlin-js/issues/37)).
  Only the `template { }` builder makes up for it, in its own code path (`appendTemplate`), checked once per template:
  the generic path (`appendElement`, `element`, `invoke`, `plus`) must stay free of any template condition, as with the detection removed above,
  so `template.content { }` / `template.content + { }` on an existing template knowingly stay uncorrected there (pinned by a test in `DomDslTest`).
  The block builds into a fragment of a throwaway XHTML document rather than of the template's own document,
  as that one may be live: custom element constructors would run and images would load for nodes meant to be inert.
  Do not swap the throwaway document for `createElementNS` with the HTML namespace either:
  it parses the name as a qualified one, so `"my:component"` loses its prefix to `prefix`, and `"xml:data"` and `"xmlns"` throw, none of which `createElement` does.

- Every function running a builder block declares `contract { callsInPlace(block, InvocationKind.EXACTLY_ONCE) }`, so that a `val` can be initialized in the block —
  a new tag function needs it too, as do the non-inline helpers the block is passed through (`appendElement`).
  The contract is front-end only: the generated JS is byte-identical with and without it, so it is no optimization.
  `plus` cannot have one (`Contracts are not allowed for operator plus`), unlike `invoke`.
  A tag function must call its block in a lambda, `element("div", klass) { block() }`, not hand it over as `element("div", klass, block = block)`:
  the compiler does not follow the block into the `element` member and warns `Leaked in-place lambda` and `Wrong invocation kind` (two or three warnings per function), while the generated JS is the same.
- Do not add a top-level `val` with a non-`const` initializer to a file of the DSL, not even a shared empty lambda:
  Kotlin/JS initializes such properties lazily, with a guard in the functions of the file, and a single one in `DomDsl.kt` made a small consumer bundle 780 B (17%) bigger.
  Use a `const val`, a function, or a lambda literal inside a function instead.
- Compiler warnings are printed only when a compile task actually runs — an up-to-date or cached task prints none,
  so check a change for warnings with `./gradlew compileKotlinJs compileTestKotlinJs --rerun-tasks`.
  `ExperimentalContracts` is opted into for the whole module in `build.gradle.kts`, an exception to the narrowest-scope rule, as some 185 functions need it;
  it does not oblige the consumers, as a contract is not part of a signature.

- The element builders (`element`, `elementNs`, `svgElement`, the HTML/SVG tag functions) are `inline`, but only as thin wrappers:
  the creation logic must stay in the non-inline `appendElement` / `appendElementNs` / `appendSvgElement` helpers taking the bare element.
  Inlining the creation logic itself copied it to every call site,
  making the minified JS of a consumer about 3x larger (and its gzip about 3x worse, since each copy gets unique local names),
  while fully non-inline tag functions cost one function with default-argument stubs per tag (a small DSL-only app measured 19% bigger, the xemantic-ui demo 0.2%).
  Keep `inline` only for a helper whose body is a single trivial expression; `String.unaryPlus` stays non-inline.
  `AriaBuilder.get` / `set` are non-inline for the same reason (about 6-8% of a consumer bundle),
  but a tempting follow-up measured *worse* and should not be retried:
  making the typed `AriaBuilder.label` / `hidden` / … properties non-inline (each becomes a function that outweighs its call sites).
  `AriaBuilder` as a `value class` depends on the consumer's target:
  its constructor compiles to an identity function,
  which the minifier erases in an ES2015 bundle (about 3% smaller, 1% gzipped, no allocation per `aria` access),
  but cannot inline across the per-library modules of an ES5 bundle (about 0.6% bigger).
  ES2015 or later is the setup the README recommends, so that is the one to optimize for.
  Being a value class does not change the verdict on `get` / `set`: inlined again they measured 8% bigger,
  as only a `set` of a string literal folds to a bare `setAttribute` — any other value drags the set-or-remove branch along.
  `DataBuilder.get` / `set` stay inline, as their bodies are small enough that it makes no measurable difference.

## Anti-patterns to avoid

- Do not add content to this file that is already discoverable by reading the source or build scripts — that inflates context without adding signal, reducing AI agent task success rates (see [arxiv 2602.11988](https://arxiv.org/abs/2602.11988)).
