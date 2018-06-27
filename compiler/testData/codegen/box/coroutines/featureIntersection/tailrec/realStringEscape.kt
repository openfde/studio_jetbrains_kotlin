// WITH_RUNTIME
// WITH_COROUTINES
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
import helpers.*
import kotlin.coroutines.experimental.*
=======
// COMMON_COROUTINES_TEST
import helpers.*
import COROUTINES_PACKAGE.*
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

suspend fun escapeChar(c : Char) : String? = when (c) {
    '\\' -> "\\\\"
    '\n' -> "\\n"
    '"'  -> "\\\""
    else -> "" + c
}

tailrec suspend fun String.escape(i : Int = 0, result : StringBuilder = StringBuilder()) : String =
        if (i == length) result.toString()
        else escape(i + 1, result.append(escapeChar(get(i))))

fun builder(c: suspend () -> Unit) {
    c.startCoroutine(EmptyContinuation)
}

fun box() : String {
    var res = ""
    builder {
        res = "test me not \\".escape()
    }
    return if (res == "test me not \\\\") "OK" else res
}
