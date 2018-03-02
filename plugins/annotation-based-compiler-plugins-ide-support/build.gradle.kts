
apply { plugin("kotlin") }

jvmTarget = "1.6"

dependencies {
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
    compile(project(":compiler:cli-common"))
    compile(project(":idea"))
    compile(project(":idea:idea-jps-common"))
    compile(project(":idea:idea-gradle"))
    compile(project(":idea:idea-maven"))
    //compileOnly(ideaPluginDeps("maven", "maven-server-api", plugin = "maven"))
<<<<<<< HEAD   (ff3aea *TEMP* Build against AS 3.2 snapshot)
    compileOnly(ideaPluginDeps("gradle-api", "gradle", plugin = "gradle"))
=======
    compileOnly(ideaPluginDeps("gradle-tooling-api", "gradle", plugin = "gradle"))
>>>>>>> BRANCH (144e7b Update intellij-core version for AS 3.1.0.5)
    compileOnly(ideaSdkDeps("openapi", "idea"))
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

