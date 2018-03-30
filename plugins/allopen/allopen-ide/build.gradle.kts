
description = "Kotlin AllOpen IDEA Plugin"

apply { plugin("kotlin") }

jvmTarget = "1.6"

dependencies {
    compile(project(":kotlin-allopen-compiler-plugin"))
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:cli-common"))
    compile(project(":idea"))
    compile(project(":idea:idea-jps-common"))
    compile(project(":plugins:annotation-based-compiler-plugins-ide-support"))
<<<<<<< HEAD   (e34fe7 Merge 1.2.31 and patches into studio-master-dev)
    compile(ideaSdkDeps("openapi", "idea", "util"))
    //compile(ideaPluginDeps("maven", plugin = "maven"))
=======
    compile(ideaSdkDeps("openapi", "idea"))
    compile(ideaPluginDeps("maven", plugin = "maven"))
>>>>>>> BRANCH (80a055 Idea version set to `181.2784.17` (first EAP))
    compile(ideaPluginDeps("gradle-api", "gradle", plugin = "gradle"))
}


sourceSets {
    "main" { projectDefault() }
    "test" {}
}

runtimeJar()

ideaPlugin()

