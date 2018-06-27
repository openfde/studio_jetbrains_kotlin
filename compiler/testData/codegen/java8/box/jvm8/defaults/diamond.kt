// !API_VERSION: 1.3
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// !ENABLE_JVM_DEFAULT
=======
// !JVM_DEFAULT_MODE: enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
// JVM_TARGET: 1.8
// WITH_REFLECT
// FULL_JDK

interface Test {
    @JvmDefault
    fun test(): String {
        return "Test"
    }
}

open class TestClass : Test {

}


interface Test2 : Test {
    @JvmDefault
    override fun test(): String {
        return "Test2"
    }
}

interface Test3 : Test2 {

}


class TestClass2 : TestClass(), Test3 {

}

fun box(): String {
    val test = TestClass2().test()
    if (test != "Test2") return "fail 1: $test"
    checkNoMethod(TestClass::class.java, "test")
    checkNoMethod(Test3::class.java, "test")
    checkNoMethod(TestClass2::class.java, "test")

    return "OK"
}

fun checkNoMethod(clazz: Class<*>, name: String) {
    try {
        clazz.getDeclaredMethod(name)
    }
    catch (e: NoSuchMethodException) {
        return
    }
    throw AssertionError("fail " + clazz)
}
