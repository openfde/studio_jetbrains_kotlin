
apply { plugin("kotlin") }

dependencies {
    compile(project(":compiler:util"))
    compile(ideaSdkCoreDeps("intellij-core"))
    compile(ideaPluginDeps("gradle-api", plugin = "gradle"))
<<<<<<< HEAD   (e34fe7 Merge 1.2.31 and patches into studio-master-dev)
    compile(ideaPluginDeps("android", "android-common", "sdk-common", plugin = "android"))
    compile(ideaSdkDeps("android-base-common"))
=======
    compile(ideaPluginDeps("android", "android-common", "android-base-common", "sdk-common", plugin = "android"))
>>>>>>> BRANCH (80a055 Idea version set to `181.2784.17` (first EAP))
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

