
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
/*


apply { plugin("kotlin") }
=======
plugins {
    kotlin("jvm")
}
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

dependencies {
    compileOnly(project(":idea"))
    compileOnly(project(":idea:idea-maven"))
    compileOnly(project(":idea:idea-gradle"))
    compileOnly(project(":idea:idea-jvm"))

    compile(intellijDep())
    runtimeOnly(files(toolsJar()))
}

val intellijUltimateEnabled : Boolean by rootProject.extra

val ideaUltimatePluginDir: File by rootProject.extra
val ideaUltimateSandboxDir: File by rootProject.extra

if (intellijUltimateEnabled) {
    runIdeTask("runUltimate", ideaUltimatePluginDir, ideaUltimateSandboxDir) {
        dependsOn(":dist", ":ideaPlugin", ":ultimate:ideaUltimatePlugin")
    }
}



*/