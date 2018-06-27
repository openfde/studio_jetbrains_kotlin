
description = "Kotlin Gradle Tooling support"

plugins {
    kotlin("jvm")
    id("jps-compatible")
}

jvmTarget = "1.6"

dependencies {
    compile(projectDist(":kotlin-stdlib"))
    compile(project(":compiler:cli-common"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    compile(intellijPluginDep("gradle")) {
        includeJars("gradle-api",
                    "gradle-tooling-extension-api",
                    "gradle",
                    rootProject = rootProject)
    }
=======
    compile(intellijPluginDep("gradle"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

runtimeJar()

ideaPlugin()
