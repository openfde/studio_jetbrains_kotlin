// !API_VERSION: 1.3
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// !ENABLE_JVM_DEFAULT
=======
// !JVM_DEFAULT_MODE: enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
// JVM_TARGET: 1.8
// WITH_RUNTIME

interface Test<T> {
    @JvmDefault
    var test: T
        get() = null!!
        set(value) {
            null!!
        }
}
var result = "fail"

interface Test2 : Test<String> {
    @JvmDefault
    override var test: String
        get() = result
        set(value) {
            result = value
        }
}

class TestClass : Test2

fun <T> execute(t: Test<T>, p: T): T {
    t.test = p
    return t.test
}

fun box(): String {
    return execute(TestClass(), "OK")
}
