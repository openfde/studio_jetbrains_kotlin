
apply { plugin("kotlin") }
apply { plugin("jps-compatible") }

dependencies {
    compile(project(":compiler:util"))
    compile(project(":compiler:frontend"))
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    compileOnly(intellijDep()) { includeJars("idea", "openapi", "util", "java-api", "jdom") }
=======
    compileOnly(intellijDep()) { includeJars("openapi", "platform-api", "platform-impl", "java-api", "util", "jdom") }
>>>>>>> BRANCH (1c5c60 Discard test that doesn't compile)
}

sourceSets {
    "main" { projectDefault() }
    "test" {}
}

