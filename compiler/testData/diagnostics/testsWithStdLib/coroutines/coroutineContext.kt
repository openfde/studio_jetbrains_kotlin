// !DIAGNOSTICS: -UNUSED_PARAMETER
// SKIP_TXT

import kotlin.coroutines.experimental.*

fun ordinal() {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR, ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
    <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
}

suspend fun named() {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    kotlin.coroutines.experimental.coroutineContext
    coroutineContext
}

class A {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    val coroutineContextOld = kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR, ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    val coroutineContextNew = kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
    val context = <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
}

class Controller {
    fun ordinal() {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
        kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR, ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
        kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
        <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!>
    }

    suspend fun named() {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
        kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
        kotlin.coroutines.experimental.coroutineContext
        coroutineContext
    }

    suspend fun severalArgs(s: String, a: Any) {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
        kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR!>coroutineContext<!>
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
        kotlin.coroutines.experimental.coroutineContext
        coroutineContext
    }
}

fun builder(c: () -> CoroutineContext) = {}
fun builderSuspend(c: suspend () -> CoroutineContext) = {}

fun builderSeveralArgs(c: (Int, Int, Int) -> CoroutineContext) = {}
fun builderSuspendSeveralArgs(c: suspend (Int, Int, Int) -> CoroutineContext) = {}

fun test() {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    builder { kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR, ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    builder { kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builder { <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    builderSuspend { kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR!>coroutineContext<!> }
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    builderSuspend { kotlin.coroutines.experimental.coroutineContext }
    builderSuspend { coroutineContext }
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    builderSeveralArgs {_, _,_ -> kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR, ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builderSeveralArgs {_, _,_ -> kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builderSeveralArgs {_, _,_ -> <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builderSuspendSeveralArgs {_, _,_ -> kotlin.coroutines.experimental.intrinsics.<!DEPRECATION_ERROR!>coroutineContext<!>}
    builderSuspendSeveralArgs {_, _,_ -> kotlin.coroutines.experimental.coroutineContext}
    builderSuspendSeveralArgs {_, _,_ -> coroutineContext}
=======
    builderSeveralArgs { _, _, _ -> kotlin.coroutines.experimental.<!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builderSeveralArgs { _, _, _ -> <!ILLEGAL_SUSPEND_PROPERTY_ACCESS!>coroutineContext<!> }
    builderSuspendSeveralArgs { _, _, _ -> kotlin.coroutines.experimental.coroutineContext }
    builderSuspendSeveralArgs { _, _, _ -> coroutineContext }
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}
