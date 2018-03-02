<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
// PROBLEM: none

=======
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
object O

fun foo(arg: Any) {
    when (arg) {
        <caret>is O -> {
        }
    }
}