// CORRECT_ERROR_TYPES
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
// EXPECTED_ERROR(kotlin:9:5) cannot find symbol
=======
// EXPECTED_ERROR(11;5) cannot find symbol (Kotlin location: /maxErrorCount.kt: (9, 5))
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
// JAVAC_OPTION -Xmaxerrs=1

@file:Suppress("UNRESOLVED_REFERENCE")
import kotlin.reflect.KClass

class Test {
    fun a(a: ABC, b: BCD) {}
}

// There are two errors (unresolved identifier ABC, BCD) actually.
// But we specified the max error count, so the error output is limited.