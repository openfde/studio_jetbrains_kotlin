// !API_VERSION: 1.3
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// !ENABLE_JVM_DEFAULT
=======
// !JVM_DEFAULT_MODE: enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
// JVM_TARGET: 1.8
// WITH_RUNTIME

interface Test {
    @JvmDefault
    fun test(): String {
        return inlineProp
    }

    fun testDefaultImpls(): String {
        return inlineProp
    }

    @JvmDefault
    private inline val inlineProp: String
        get() = "OK"

}

class TestClass : Test {

}

fun box(): String {
    val foo = TestClass()
    if (foo.test() != "OK") return "fail: ${foo.test()}"
    return foo.testDefaultImpls()
}
