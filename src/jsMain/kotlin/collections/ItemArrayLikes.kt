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

package com.xemantic.kotlin.js.collections

import org.w3c.dom.ItemArrayLike
import kotlin.contracts.contract

public inline fun <T> ItemArrayLike<T>.forEach(
    crossinline action: (T) -> Unit
) {
    contract { callsInPlace(action) }
    for (i in 0 until length) {
        val item = item(i)!!
        action(item)
    }
}
