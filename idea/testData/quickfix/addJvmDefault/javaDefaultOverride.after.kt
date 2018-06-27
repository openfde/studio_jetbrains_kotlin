// "Add '@JvmDefault' annotation" "true"
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
// COMPILER_ARGUMENTS: -Xenable-jvm-default
=======
// COMPILER_ARGUMENTS: -Xjvm-default=enable
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
// WITH_RUNTIME
interface Bar : Foo {
    <caret>@JvmDefault
    override fun foo() {

    }
}
