
description = "Kotlin NoArg IDEA Plugin"

apply { plugin("kotlin") }

jvmTarget = "1.6"

dependencies {
    compile(project(":kotlin-noarg-compiler-plugin"))
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:frontend.java"))
    compile(project(":compiler:backend"))
    compile(project(":compiler:cli-common"))
    compile(project(":idea"))
    compile(project(":idea:idea-jps-common"))
    compile(project(":plugins:annotation-based-compiler-plugins-ide-support"))
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
    compile(ideaSdkDeps("openapi", "idea", "util"))
    //compile(ideaPluginDeps("maven", plugin = "maven"))
    compile(ideaPluginDeps("gradle-api", "gradle", plugin = "gradle"))
=======
    compile(ideaSdkDeps("openapi", "idea"))
    //compile(ideaPluginDeps("maven", plugin = "maven"))
    compile(ideaPluginDeps("gradle-tooling-api", "gradle", plugin = "gradle"))
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
}


sourceSets {
    "main" { projectDefault() }
    "test" {}
}

runtimeJar()

ideaPlugin()
