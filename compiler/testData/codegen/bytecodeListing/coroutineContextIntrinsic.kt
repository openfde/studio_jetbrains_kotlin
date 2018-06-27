// WITH_RUNTIME
// COMMON_COROUTINES_TEST
import COROUTINES_PACKAGE.*
import COROUTINES_PACKAGE.intrinsics.*

suspend fun suspendHere(ctx: CoroutineContext) = suspendCoroutineOrReturn<String> { x ->
    if (x.context == ctx) x.resume("OK") else x.resume("FAIL")
}

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
@Suppress("DEPRECATION_ERROR")
suspend fun mustBeTailCallOld(): String {
    return suspendHere(kotlin.coroutines.experimental.intrinsics.coroutineContext)
}

suspend fun mustBeTailCallNew(): String {
    return suspendHere(kotlin.coroutines.experimental.coroutineContext)
=======
suspend fun mustBeTailCall(): String {
    return suspendHere(coroutineContext)
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}

suspend fun retrieveCoroutineContext(): CoroutineContext =
    suspendCoroutineOrReturn { cont -> cont.context }

suspend fun notTailCall(): String {
    return suspendHere(retrieveCoroutineContext())
}