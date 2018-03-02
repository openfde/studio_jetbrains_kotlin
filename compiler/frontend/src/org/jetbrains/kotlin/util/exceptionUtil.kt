/*
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
 * Copyright 2000-2017 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license
 * that can be found in the license/LICENSE.txt file.
=======
 * Copyright 2010-2017 JetBrains s.r.o.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
 */

package org.jetbrains.kotlin.util

import com.intellij.openapi.application.ApplicationManager

fun getExceptionMessage(
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
    subsystemName: String,
    message: String,
    cause: Throwable?,
    location: String?
=======
        subsystemName: String,
        message: String,
        cause: Throwable?,
        location: String?
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
): String = ApplicationManager.getApplication().runReadAction<String> {
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
    val result = StringBuilder(subsystemName + " Internal error: ").append(message).append("\n")
    if (cause != null) {
        val causeMessage = cause.message
        result.append("Cause: ").append(causeMessage ?: cause.toString()).append("\n")
=======
        val result = StringBuilder(subsystemName + " Internal error: ").append(message).append("\n")
        if (cause != null) {
            val causeMessage = cause.message
            result.append("Cause: ").append(causeMessage ?: cause.toString()).append("\n")
        }

        if (location != null) {
            result.append("File being compiled and position: ").append(location).append("\n")
        }
        else {
            result.append("Element is unknown")
        }

        if (cause != null) {
            result.append("The root cause was thrown at: ").append(where(cause))
        }

        result.toString()
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
    }

    if (location != null) {
        result.append("File being compiled at position: ").append(location).append("\n")
    } else {
        result.append("Element is unknown")
    }

    if (cause != null) {
        result.append("The root cause was thrown at: ").append(where(cause))
    }

    result.toString()
}

private fun where(cause: Throwable): String {
    val stackTrace = cause.stackTrace
    if (stackTrace != null && stackTrace.size > 0) {
        return stackTrace[0].fileName + ":" + stackTrace[0].lineNumber
    }
    return "unknown"
}
