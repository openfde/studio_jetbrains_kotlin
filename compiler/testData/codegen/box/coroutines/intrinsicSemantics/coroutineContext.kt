// WITH_RUNTIME
// WITH_COROUTINES
// COMMON_COROUTINES_TEST
import helpers.*
import COROUTINES_PACKAGE.*
import kotlin.test.assertEquals

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
@Suppress("DEPRECATION_ERROR")
suspend fun suspendHereOld() =
    if (kotlin.coroutines.experimental.intrinsics.coroutineContext != EmptyCoroutineContext)
        "${kotlin.coroutines.experimental.intrinsics.coroutineContext} != $EmptyCoroutineContext"
    else
        "OK"

suspend fun suspendHereNew() =
=======
suspend fun suspendHere() =
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    if (coroutineContext != EmptyCoroutineContext)
        "${coroutineContext} != $EmptyCoroutineContext"
    else
        "OK"

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
@Suppress("DEPRECATION_ERROR")
suspend fun multipleArgsOld(a: Any, b: Any, c: Any) =
    if (kotlin.coroutines.experimental.intrinsics.coroutineContext != EmptyCoroutineContext)
        "${kotlin.coroutines.experimental.intrinsics.coroutineContext} != $EmptyCoroutineContext"
    else
        "OK"

suspend fun multipleArgsNew(a: Any, b: Any, c: Any) =
=======
suspend fun multipleArgs(a: Any, b: Any, c: Any) =
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    if (coroutineContext != EmptyCoroutineContext)
        "${coroutineContext} != $EmptyCoroutineContext"
    else
        "OK"

fun builder(c: suspend () -> String): String {
    var fromSuspension: String? = null

    val continuation = object : Continuation<String> {
        override val context: CoroutineContext
            get() = EmptyCoroutineContext

        override fun resumeWithException(exception: Throwable) {
            fromSuspension = "Exception: ${exception}"
        }

        override fun resume(value: String) {
            fromSuspension = value
        }
    }

    c.startCoroutine(continuation)

    return fromSuspension as String
}

fun box(): String {
    var res = builder { suspendHere() }
    if (res != "OK") {
        return "fail 1 $res"
    }
    res = builder { multipleArgs(1, 1, 1) }
    if (res != "OK") {
        return "fail 2 $res"
    }
    res = builder {
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
        @Suppress("DEPRECATION_ERROR")
        if (kotlin.coroutines.experimental.intrinsics.coroutineContext != EmptyCoroutineContext)
            "${kotlin.coroutines.experimental.intrinsics.coroutineContext} != $EmptyCoroutineContext"
        else
            "OK"
    }
    if (res != "OK") {
        return "fail 3 $res"
    }
    res = builder { suspendHereNew() }
    if (res != "OK") {
        return "fail 4 $res"
    }
    res = builder { multipleArgsNew(1, 1, 1) }
    if (res != "OK") {
        return "fail 5 $res"
    }
    res = builder {
=======
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
        if (coroutineContext != EmptyCoroutineContext)
            "${coroutineContext} != $EmptyCoroutineContext"
        else
            "OK"
    }
    if (res != "OK") {
        return "fail 3 $res"
    }

    return "OK"
}
