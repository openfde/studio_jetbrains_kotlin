
apply { plugin("kotlin") }

jvmTarget = "1.6"

dependencies {
    compile(projectDist(":kotlin-stdlib"))
    compile(project(":compiler:frontend"))
    compile(project(":idea")) { isTransitive = false }
    compile(project(":idea:kotlin-gradle-tooling"))
    compile(project(":kotlin-annotation-processing"))
<<<<<<< HEAD   (e34fe7 Merge 1.2.31 and patches into studio-master-dev)
    compile(ideaSdkDeps("openapi", "external-system-rt"))
=======
    compile(ideaSdkDeps("openapi", "external-system-rt", "platform-api"))
>>>>>>> BRANCH (80a055 Idea version set to `181.2784.17` (first EAP))
    compile(ideaPluginDeps("gradle-api", "gradle", plugin = "gradle"))
    compile(ideaPluginDeps("android", "android-common", "sdklib", "sdk-common", "sdk-tools", plugin = "android"))
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

val jar = runtimeJar()

ideaPlugin {
    from(jar)
}
