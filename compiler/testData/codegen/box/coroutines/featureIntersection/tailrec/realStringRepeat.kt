// WITH_RUNTIME
// WITH_COROUTINES
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// IGNORE_BACKEND_WITHOUT_CHECK: JS
import helpers.*
import kotlin.coroutines.experimental.*
=======
// DONT_RUN_GENERATED_CODE: JS
// COMMON_COROUTINES_TEST
import helpers.*
import COROUTINES_PACKAGE.*
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

tailrec suspend fun String.repeat(num : Int, acc : StringBuilder = StringBuilder()) : String =
        if (num == 0) acc.toString()
        else repeat(num - 1, acc.append(this))

fun builder(c: suspend () -> Unit) {
    c.startCoroutine(EmptyContinuation)
}

fun box() : String {
    var s: String = ""
    builder {
        s = "a".repeat(10000)
    }
    return if (s.length == 10000) "OK" else "FAIL: ${s.length}"
}
