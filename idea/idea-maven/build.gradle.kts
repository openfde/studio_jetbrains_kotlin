
plugins {
    kotlin("jvm")
    id("jps-compatible")
}

dependencies {
    compile(project(":core:util.runtime"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:frontend.java"))
    compile(project(":compiler:util"))
    compile(project(":compiler:cli-common"))
    compile(project(":kotlin-build-common"))

    compile(project(":js:js.frontend"))

    compile(project(":idea"))
    compile(project(":idea:idea-jvm"))
    compile(project(":idea:idea-jps-common"))

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijDep()) { includeJars("openapi", "idea", "gson", "jdom", "java-api", "java-impl", "extensions", "util", rootProject = rootProject) }
    excludeInAndroidStudio(rootProject) { compileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") } }
=======
    compileOnly(intellijDep())
    excludeInAndroidStudio(rootProject) { compileOnly(intellijPluginDep("maven")) }
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

    testCompile(projectTests(":idea"))
    testCompile(projectTests(":compiler:tests-common"))
    testCompile(projectTests(":idea:idea-test-framework"))

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testCompileOnly(intellijDep()) { includeJars("openapi", "idea", "gson", "java-api", "java-impl", "idea_rt", rootProject = rootProject) }
    //testCompileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") }
=======
    testCompileOnly(intellijDep())
    testCompileOnly(intellijPluginDep("maven"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

    testRuntime(projectDist(":kotlin-reflect"))
    testRuntime(project(":idea:idea-jvm"))
    testRuntime(project(":idea:idea-android"))
    testRuntime(project(":plugins:android-extensions-ide"))
    testRuntime(project(":plugins:lint"))
    testRuntime(project(":sam-with-receiver-ide-plugin"))
    testRuntime(project(":allopen-ide-plugin"))
    testRuntime(project(":noarg-ide-plugin"))
    testRuntime(project(":kotlin-scripting-idea"))

    testRuntime(intellijDep())
    // TODO: the order of the plugins matters here, consider avoiding order-dependency
    testRuntime(intellijPluginDep("junit"))
    testRuntime(intellijPluginDep("testng"))
    testRuntime(intellijPluginDep("properties"))
    testRuntime(intellijPluginDep("gradle"))
    testRuntime(intellijPluginDep("Groovy"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testRuntime(intellijPluginDep("coverage")) { includeJars("jacocoant") }
    //testRuntime(intellijPluginDep("maven"))
=======
    testRuntime(intellijPluginDep("coverage"))
    testRuntime(intellijPluginDep("maven"))
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
    testRuntime(intellijPluginDep("android"))
    testRuntime(intellijPluginDep("smali"))
}

sourceSets {
    "main" { /*projectDefault()*/ }
    "test" { /*projectDefault()*/ }
}

testsJar()

projectTest {
    workingDir = rootDir
}
