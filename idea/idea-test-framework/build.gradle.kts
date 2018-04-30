
apply { plugin("kotlin") }
apply { plugin("jps-compatible") }

dependencies {
    testCompile(project(":compiler:frontend"))
    testCompile(project(":compiler:frontend.script"))
    testCompile(projectTests(":compiler:tests-common"))
    testCompile(project(":idea"))
    testCompile(project(":idea:idea-jvm"))
    testCompile(project(":idea:idea-core"))
    testCompile(project(":idea:idea-jps-common"))
    testCompile(project(":kotlin-test:kotlin-test-jvm"))
    testCompileOnly(project(":kotlin-reflect-api"))
    testCompile(commonDep("junit:junit"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    testCompileOnly(intellijDep()) { includeJars("openapi", "idea", "log4j", "java-api", "java-impl") }
=======
    testCompileOnly(intellijDep()) { includeJars("openapi", "platform-api", "platform-impl", "java-api", "java-impl", "idea", "log4j") }
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
}

sourceSets {
    "main" { }
    "test" { projectDefault() }
}

testsJar()