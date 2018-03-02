<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
// PROBLEM: none

=======
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
object O

fun foo(arg: Any) {
    when (arg) {
        <caret>is O -> {
        }
    }
}