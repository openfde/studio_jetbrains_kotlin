// CORRECT_ERROR_TYPES
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
// EXPECTED_ERROR(kotlin:9:5) cannot find symbol
=======
// EXPECTED_ERROR(8;5) cannot find symbol
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
// JAVAC_OPTION -Xmaxerrs=1

@file:Suppress("UNRESOLVED_REFERENCE")
import kotlin.reflect.KClass

class Test {
    fun a(a: ABC, b: BCD) {}
}

// There are two errors (unresolved identifier ABC, BCD) actually.
// But we specified the max error count, so the error output is limited.