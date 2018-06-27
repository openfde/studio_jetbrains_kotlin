// !API_VERSION: 1.3
// !JVM_TARGET: 1.8
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// !ENABLE_JVM_DEFAULT
=======
// !JVM_DEFAULT_MODE: enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
interface A {
    @JvmDefault
    val test: String
        get() = "OK"
}

interface Abstract : A {
    <!JVM_DEFAULT_REQUIRED_FOR_OVERRIDE!>override val test: String<!>
}

interface ANonDefault {
    val test: String
        get() = "ANonDefault"
}

interface B: A {
    <!JVM_DEFAULT_REQUIRED_FOR_OVERRIDE!>override val test: String<!>
        get() = "B"
}

interface C: ANonDefault, A {
    <!JVM_DEFAULT_REQUIRED_FOR_OVERRIDE!>override val test: String<!>
        get() = "C"
}

interface D: A, ANonDefault {
    <!JVM_DEFAULT_REQUIRED_FOR_OVERRIDE!>override val test: String<!>
        get() = "C"
}