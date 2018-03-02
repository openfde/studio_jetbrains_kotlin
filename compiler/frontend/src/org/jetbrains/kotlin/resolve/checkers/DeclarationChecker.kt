/*
 * Copyright 2010-2016 JetBrains s.r.o.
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
 */

package org.jetbrains.kotlin.resolve.checkers

import org.jetbrains.kotlin.config.LanguageVersionSettings
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
import org.jetbrains.kotlin.descriptors.ModuleDescriptor
=======
import org.jetbrains.kotlin.diagnostics.DiagnosticSink
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
import org.jetbrains.kotlin.incremental.components.ExpectActualTracker
import org.jetbrains.kotlin.psi.KtDeclaration
import org.jetbrains.kotlin.resolve.BindingTrace
import org.jetbrains.kotlin.resolve.DeprecationResolver

interface DeclarationChecker {
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
    fun check(declaration: KtDeclaration, descriptor: DeclarationDescriptor, context: DeclarationCheckerContext)
=======
    // TODO: Think about encapsulating these parameters into specific class like CheckerParameters when you're about to add another one
    fun check(
            declaration: KtDeclaration,
            descriptor: DeclarationDescriptor,
            diagnosticHolder: DiagnosticSink,
            bindingContext: BindingContext,
            languageVersionSettings: LanguageVersionSettings,
            expectActualTracker: ExpectActualTracker
    )
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
}

<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
class DeclarationCheckerContext(
    override val trace: BindingTrace,
    override val languageVersionSettings: LanguageVersionSettings,
    override val deprecationResolver: DeprecationResolver,
    override val moduleDescriptor: ModuleDescriptor,
    val expectActualTracker: ExpectActualTracker
) : CheckerContext
=======
interface SimpleDeclarationChecker : DeclarationChecker {
    override fun check(
            declaration: KtDeclaration,
            descriptor: DeclarationDescriptor,
            diagnosticHolder: DiagnosticSink,
            bindingContext: BindingContext,
            languageVersionSettings: LanguageVersionSettings,
            expectActualTracker: ExpectActualTracker
    ) = check(declaration, descriptor, diagnosticHolder, bindingContext)

    fun check(
            declaration: KtDeclaration,
            descriptor: DeclarationDescriptor,
            diagnosticHolder: DiagnosticSink,
            bindingContext: BindingContext
    )
}
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
