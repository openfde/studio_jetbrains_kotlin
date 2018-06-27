<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
=======
// INSPECTION_CLASS: com.android.tools.idea.lint.AndroidLintUseValueOfInspection

@Suppress("UsePropertyAccessSyntax", "UNUSED_VARIABLE", "unused", "UNUSED_PARAMETER", "DEPRECATION")
class Simple {
    fun test() {
        <warning descr="Use `Integer.valueOf(5)` instead">Integer(5)</warning>
    }
}
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
