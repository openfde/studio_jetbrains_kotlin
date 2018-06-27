
plugins {
    kotlin("jvm")
    id("jps-compatible")
}

jvmTarget = "1.6"

dependencies {
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:cli-common"))
    compile(project(":idea"))
    compile(project(":idea:idea-jvm"))
    compile(project(":idea:idea-jps-common"))
    compile(project(":idea:idea-gradle"))
    compile(project(":idea:idea-maven"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    excludeInAndroidStudio(rootProject) { compileOnly(intellijPluginDep("maven")) { includeJars("maven", "maven-server-api") } }
    compileOnly(intellijPluginDep("gradle")) { includeJars("gradle-api", "gradle", rootProject = rootProject) }
    compileOnly(intellijDep()) { includeJars("openapi", "idea", "extensions", "jdom", "util") }
=======
    excludeInAndroidStudio(rootProject) { compileOnly(intellijPluginDep("maven")) }
    compileOnly(intellijPluginDep("gradle"))
    compileOnly(intellijDep())
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
 }

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

