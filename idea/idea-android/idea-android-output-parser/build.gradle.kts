
plugins {
    kotlin("jvm")
}

apply { plugin("jps-compatible") }

apply { plugin("jps-compatible") }

dependencies {
    compile(project(":compiler:util"))
    compileOnly(intellijCoreDep()) { includeJars("intellij-core") }
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijDep()) { includeJars("guava", "android-base-common", rootProject = rootProject) }
    compileOnly(intellijPluginDep("gradle")) { includeJars("gradle-api", rootProject = rootProject) }
    compileOnly(intellijPluginDep("android")) { includeJars("android", "android-common", "sdk-common") }
=======
    compileOnly(intellijDep())
    compileOnly(intellijPluginDep("gradle"))
    compileOnly(intellijPluginDep("android"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

