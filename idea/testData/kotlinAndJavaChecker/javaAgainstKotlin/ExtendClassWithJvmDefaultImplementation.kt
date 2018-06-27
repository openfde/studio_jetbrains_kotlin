package test

interface KotlinInterface {
    @JvmDefault
    fun bar() {

    }

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
//    @JvmDefault
//    val foo: String
//        get() = "123"
=======
    @JvmDefault
    var foo: String
        get() = "123"
        set(field) {

        }
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}


abstract class KotlinClass : KotlinInterface {

}