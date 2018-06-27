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

tailrec suspend fun sum(x: Long, sum: Long): Long {
    if (x == 0.toLong()) return sum
    return sum(x - 1, sum + x)
}

fun builder(c: suspend () -> Unit) {
    c.startCoroutine(EmptyContinuation)
}

fun box() : String {
    var sum: Long = 0L
    builder {
        sum = sum(1000000, 0)
    }
    if (sum != 500000500000.toLong()) return "Fail $sum"
    return "OK"
}