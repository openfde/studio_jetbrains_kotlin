
apply { plugin("kotlin") }
apply { plugin("jps-compatible") }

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
=======
    compileOnly(intellijDep()) { includeJars("openapi", "idea", "platform-api", "platform-impl", "java-api", "java-impl", "gson", "jdom", "extensions", "util", rootProject = rootProject) }
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
    excludeInAndroidStudio(rootProject) { compileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") } }

    testCompile(projectTests(":idea"))
    testCompile(projectTests(":compiler:tests-common"))
    testCompile(projectTests(":idea:idea-test-framework"))

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testCompileOnly(intellijDep()) { includeJars("openapi", "idea", "gson", "java-api", "java-impl", "idea_rt", rootProject = rootProject) }
    //testCompileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") }
=======
    testCompileOnly(intellijDep()) { includeJars("openapi", "platform-api", "platform-impl", "java-api", "java-impl", "idea", "gson", "idea_rt", rootProject = rootProject) }
    testCompileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") }
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)

    testRuntime(projectDist(":kotlin-reflect"))
    testRuntime(project(":idea:idea-jvm"))
    testRuntime(project(":idea:idea-android"))
    testRuntime(project(":plugins:android-extensions-ide"))
    testRuntime(project(":plugins:lint"))
    testRuntime(project(":sam-with-receiver-ide-plugin"))
    testRuntime(project(":allopen-ide-plugin"))
    testRuntime(project(":noarg-ide-plugin"))

    testRuntime(intellijDep())
    // TODO: the order of the plugins matters here, consider avoiding order-dependency
    testRuntime(intellijPluginDep("junit"))
    testRuntime(intellijPluginDep("testng")) { includeJars("jcommander", "resources_en") }
    testRuntime(intellijPluginDep("properties")) { includeJars("resources_en") }
    testRuntime(intellijPluginDep("gradle"))
    testRuntime(intellijPluginDep("Groovy"))
    testRuntime(intellijPluginDep("coverage")) { includeJars("jacocoant") }
    //testRuntime(intellijPluginDep("maven"))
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
    doFirst {
        systemProperty("idea.home.path", intellijRootDir().canonicalPath)
    }
}
