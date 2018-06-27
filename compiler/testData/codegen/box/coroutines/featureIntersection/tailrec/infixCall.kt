// WITH_RUNTIME
// WITH_COROUTINES
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// IGNORE_BACKEND_WITHOUT_CHECK: JS

import helpers.*
import kotlin.coroutines.experimental.*
=======
// COMMON_COROUTINES_TEST
// DONT_RUN_GENERATED_CODE: JS

import helpers.*
import COROUTINES_PACKAGE.*
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

tailrec suspend infix fun Int.test(x : Int) : Int {
    if (this > 1) {
        return (this - 1) test x
    }
    return this
}

fun builder(c: suspend () -> Unit) {
    c.startCoroutine(EmptyContinuation)
}

fun box() : String {
    var res = ""
    builder {
        res = if (1000000.test(1000000) == 1) "OK" else "FAIL"
    }
    return res
}