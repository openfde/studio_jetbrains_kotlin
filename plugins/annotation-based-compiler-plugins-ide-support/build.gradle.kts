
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
<<<<<<< HEAD   (e34fe7 Merge 1.2.31 and patches into studio-master-dev)
    //compileOnly(ideaPluginDeps("maven", "maven-server-api", plugin = "maven"))
=======
    compileOnly(ideaPluginDeps("maven", "maven-server-api", plugin = "maven"))
>>>>>>> BRANCH (80a055 Idea version set to `181.2784.17` (first EAP))
    compileOnly(ideaPluginDeps("gradle-api", "gradle", plugin = "gradle"))
    compileOnly(ideaSdkDeps("openapi", "idea"))
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

