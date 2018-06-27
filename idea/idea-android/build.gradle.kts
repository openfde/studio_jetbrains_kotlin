
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm")
    id("jps-compatible")
}

dependencies {
    testRuntime(intellijDep())

    compileOnly(project(":kotlin-reflect-api"))
    compile(project(":compiler:util"))
    compile(project(":compiler:light-classes"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:frontend.java"))
    compile(project(":idea"))
    compile(project(":idea:idea-jvm"))
    compile(project(":idea:idea-core"))
    compile(project(":idea:ide-common"))
    compile(project(":idea:idea-gradle"))

    compile(androidDxJar())

    compileOnly(project(":kotlin-android-extensions-runtime"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijDep()) { includeJars("openapi", "java-api", "java-impl", "idea", "extensions", "util", "guava", "android-base-common", rootProject = rootProject) }
    compileOnly(intellijPluginDep("android")) {
        includeJars("android", "android-common", "sdk-common", "sdklib", "sdk-tools", "layoutlib-api")
    }
=======
    compileOnly(intellijDep())
    compileOnly(intellijPluginDep("android"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

    testCompile(projectDist(":kotlin-test:kotlin-test-jvm"))
    testCompile(projectTests(":idea:idea-test-framework")) { isTransitive = false }
    testCompile(project(":plugins:lint")) { isTransitive = false }
    testCompile(project(":idea:idea-jvm"))
    testCompile(projectTests(":compiler:tests-common"))
    testCompile(projectTests(":idea"))
    testCompile(projectTests(":idea:idea-gradle"))
    testCompile(commonDep("junit:junit"))

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testCompile(intellijDep()) { includeJars("android-base-common", "gson", rootProject = rootProject) }
=======
    testCompile(intellijDep())
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    testCompile(intellijPluginDep("properties"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testCompileOnly(intellijDep()) { includeJars("java-api", "java-impl") }
    testCompileOnly(intellijPluginDep("android")) {
        includeJars("android", "android-common", "build-common", "sdk-common", "sdklib", "sdk-tools", "layoutlib-api")
    }
=======
    testCompileOnly(intellijPluginDep("android"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

    testRuntime(projectDist(":kotlin-reflect"))
    testRuntime(project(":plugins:android-extensions-ide"))
    testRuntime(project(":plugins:kapt3-idea"))
    testRuntime(project(":sam-with-receiver-ide-plugin"))
    testRuntime(project(":noarg-ide-plugin"))
    testRuntime(project(":allopen-ide-plugin"))
    testRuntime(project(":kotlin-scripting-idea"))

    testRuntime(intellijPluginDep("android"))
    testRuntime(intellijPluginDep("smali"))
    testRuntime(intellijPluginDep("copyright"))
    testRuntime(intellijPluginDep("coverage"))
    testRuntime(intellijPluginDep("gradle"))
    testRuntime(intellijPluginDep("Groovy"))
    testRuntime(intellijPluginDep("IntelliLang"))
    testRuntime(intellijPluginDep("java-decompiler"))
    testRuntime(intellijPluginDep("java-i18n"))
    testRuntime(intellijPluginDep("junit"))
    //testRuntime(intellijPluginDep("maven"))
    testRuntime(intellijPluginDep("testng"))
}

sourceSets {
    "main" { projectDefault() }
    "test" { projectDefault() }
}

projectTest {
    workingDir = rootDir
    useAndroidSdk()
}

testsJar {}

