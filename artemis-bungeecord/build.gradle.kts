plugins {
    id("com.gradleup.shadow") version "9.4.1"
}

dependencies {
    val bungeecordVersion = rootProject.property("bungeecord_version").toString()

    implementation(project(":artemis-api"))

    compileOnly("net.md-5:bungeecord-api:$bungeecordVersion")
}