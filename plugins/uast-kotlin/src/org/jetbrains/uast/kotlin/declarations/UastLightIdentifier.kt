/*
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
 */

package org.jetbrains.uast.kotlin.declarations

<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
=======
import com.intellij.openapi.application.ApplicationManager
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.PsiIdentifier
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.impl.source.tree.LeafPsiElement
<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
=======
import com.intellij.psi.util.parents
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
import org.jetbrains.kotlin.asJava.elements.KtLightIdentifier
<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
import org.jetbrains.kotlin.psi.KtElement
import org.jetbrains.kotlin.psi.KtNamedDeclaration
=======
import org.jetbrains.kotlin.psi.*
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
import org.jetbrains.uast.UElement
import org.jetbrains.uast.UIdentifier
import org.jetbrains.uast.kotlin.unwrapFakeFileForLightClass
import org.jetbrains.uast.toUElement

class UastLightIdentifier(lightOwner: PsiNameIdentifierOwner, ktDeclaration: KtNamedDeclaration?) :
    KtLightIdentifier(lightOwner, ktDeclaration) {
    override fun getContainingFile(): PsiFile = unwrapFakeFileForLightClass(super.getContainingFile())
}

class KotlinUIdentifier private constructor(
<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
    override val javaPsi: PsiIdentifier?,
    override val sourcePsi: PsiElement?,
    override val psi: PsiElement?,
    givenParent: UElement?
) : UIdentifier(psi, givenParent) {

    init {
        assert(sourcePsi == null || sourcePsi is LeafPsiElement || sourcePsi is KtElement, { "sourcePsi should be physical" })
    }

    override val uastParent: UElement? by lazy { givenParent ?: sourcePsi?.parent?.toUElement() }

    constructor(javaPsi: PsiIdentifier?, sourcePsi: PsiElement?, uastParent: UElement?) : this(javaPsi, sourcePsi, javaPsi, uastParent)
=======
    override val javaPsi: PsiElement?,
    override val sourcePsi: PsiElement?,
    override val psi: PsiElement?,
    givenParent: UElement?
) : UIdentifier(psi, givenParent) {

    init {
        if (ApplicationManager.getApplication().isUnitTestMode && !acceptableSourcePsi(sourcePsi))
            throw AssertionError("sourcePsi should be physical leaf element but got $sourcePsi of (${sourcePsi?.javaClass})")
    }

    private fun acceptableSourcePsi(sourcePsi: PsiElement?): Boolean {
        if (sourcePsi == null) return true
        if (sourcePsi is LeafPsiElement) return true
        if (sourcePsi is KtElement && sourcePsi.firstChild == null) return true
        return false
    }

    override val uastParent: UElement? by lazy {
        if (givenParent != null) return@lazy givenParent
        val parent = sourcePsi?.parent ?: return@lazy null
        getIdentifierParentForCall(parent) ?: parent.toUElement()
    }

    private fun getIdentifierParentForCall(parent: PsiElement): UElement? {
        val parentParent = parent.parent
        if (parentParent is KtCallElement && parentParent.calleeExpression == parent) { // method identifiers in calls
            return parentParent.toUElement()
        }
        (parent.parents().take(3).find { it is KtTypeReference && it.parent is KtConstructorCalleeExpression })?.let {
            return it.parent.parent.toUElement()
        }
        return null
    }

    constructor(javaPsi: PsiElement?, sourcePsi: PsiElement?, uastParent: UElement?) : this(javaPsi, sourcePsi, javaPsi, uastParent)
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
    constructor(sourcePsi: PsiElement?, uastParent: UElement?) : this(null, sourcePsi, sourcePsi, uastParent)
}