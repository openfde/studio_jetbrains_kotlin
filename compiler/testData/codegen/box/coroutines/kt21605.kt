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

interface Consumer { fun consume(s: String) }

inline fun crossInlineBuilder(crossinline block: (String) -> Unit) = object : Consumer {
    override fun consume(s: String) {
        block(s)
    }
}

fun builder(block: suspend Unit.() -> Unit) {
    block.startCoroutine(Unit, EmptyContinuation)
}

class Container {
    var y: String = "FAIL"

    val consumer = crossInlineBuilder { s ->
        builder {
            y = s
        }
    }
}

fun box(): String {
    val container = Container()
    container.consumer.consume("OK")
    return container.y
}
