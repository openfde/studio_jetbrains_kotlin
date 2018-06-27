// !API_VERSION: 1.3
// !JVM_TARGET: 1.8
interface B {

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    fun test()<!> {}

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    abstract fun test2(s: String = "")<!>

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    abstract fun test3()<!>


    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    abstract val prop: String<!>

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    abstract val prop2: String<!>

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    val prop3: String<!>
        get() = ""

    <!JVM_DEFAULT_IN_DECLARATION!>@JvmDefault
    var prop4: String<!>
        get() = ""
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
        set(value) {}
=======
        set(<!UNUSED_PARAMETER!>value<!>) {}
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}