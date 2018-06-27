
plugins {
    kotlin("jvm")
    id("jps-compatible")
}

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
    testCompileOnly(intellijDep())
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
}

sourceSets {
    "main" { }
    "test" { projectDefault() }
}

testsJar()