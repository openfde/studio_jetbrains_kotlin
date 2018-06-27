<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
=======
// INSPECTION_CLASS: com.android.tools.idea.lint.AndroidLintSQLiteStringInspection

import android.database.sqlite.SQLiteDatabase

fun test(db: SQLiteDatabase) {
    <warning descr="Using column type STRING; did you mean to use TEXT? (STRING is a numeric type and its value can be adjusted; for example, strings that look like integers can drop leading zeroes. See issue explanation for details.)">db.execSQL("CREATE TABLE COMPANY(NAME STRING)")</warning>
}
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
