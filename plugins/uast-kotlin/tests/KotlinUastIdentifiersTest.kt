/*
 * Copyright 2000-2018 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license
 * that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.uast.test.kotlin

import org.junit.Test

class KotlinUastIdentifiersTest : AbstractKotlinIdentifiersTest() {

    @Test
    fun testClassAnnotation() = doTest("ClassAnnotation")

    @Test
    fun testLocalDeclarations() = doTest("LocalDeclarations")

    @Test
    fun testConstructors() = doTest("Constructors")

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
=======
    @Test
    fun testSimpleAnnotated() = doTest("SimpleAnnotated")

    @Test
    fun testAnonymous() = doTest("Anonymous")
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

}