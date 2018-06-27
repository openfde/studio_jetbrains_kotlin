// "Add '@JvmDefault' annotation" "true"
// JVM_TARGET: 1.8
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// COMPILER_ARGUMENTS: -Xenable-jvm-default
=======
// COMPILER_ARGUMENTS: -Xjvm-default=enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
// WITH_RUNTIME
interface Foo {
    @JvmDefault
    val foo: String
        get() = ""
}
interface Bar: Foo {

    <caret>override val foo: String
        get() = ""
}
