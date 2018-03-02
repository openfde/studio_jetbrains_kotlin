/*
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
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
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
 */

package org.jetbrains.kotlin.util

import com.intellij.psi.PsiElement
import org.jetbrains.kotlin.diagnostics.DiagnosticUtils
import org.jetbrains.kotlin.utils.KotlinExceptionWithAttachments

class KotlinFrontEndException(message: String, cause: Throwable) : KotlinExceptionWithAttachments(message, cause) {
    constructor(
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
        message: String,
        cause: Throwable,
        element: PsiElement
    ) : this(getExceptionMessage("Front-end", message, cause, DiagnosticUtils.atLocation(element)), cause) {
        withAttachment(
            "element.kt",
            if (element.isValid) {
                element.text
            } else {
                "PsiElement (invalid): " + element.toString()
            }
        )
=======
            message: String,
            cause: Throwable,
            element: PsiElement
    ) : this(getExceptionMessage("Front-end", message, cause, DiagnosticUtils.atLocation(element)), cause) {
        withAttachment("element.kt", element.text)
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
    }
}
