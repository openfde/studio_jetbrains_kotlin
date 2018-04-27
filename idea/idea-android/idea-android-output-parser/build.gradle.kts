
apply { plugin("kotlin") }

apply { plugin("jps-compatible") }

dependencies {
    compile(project(":compiler:util"))
    compileOnly(intellijCoreDep()) { includeJars("intellij-core") }
    compileOnly(intellijDep()) { includeJars("guava", "android-base-common", rootProject = rootProject) }
    compileOnly(intellijPluginDep("gradle")) { includeJars("gradle-api", rootProject = rootProject) }
<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijPluginDep("android")) { includeJars("android", "android-common", "sdk-common") }
=======
    compileOnly(intellijPluginDep("android")) { includeJars("android", "android-common", "android-base-common", "sdk-common") }
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

