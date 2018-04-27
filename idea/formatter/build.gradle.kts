
apply { plugin("kotlin") }
apply { plugin("jps-compatible") }

dependencies {
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
<<<<<<< HEAD   (15cc33 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijDep()) { includeJars("idea", "openapi", "util", "java-api", "jdom") }
=======
    compileOnly(intellijDep()) { includeJars("openapi", "platform-api", "platform-impl", "java-api", "util", "jdom") }
>>>>>>> BRANCH (12ba34 Android Extensions: Fix compatibility with Android Studio 3.)
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

