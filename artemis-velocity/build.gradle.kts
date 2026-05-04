plugins {
    id("com.gradleup.shadow") version "9.4.1"
}

dependencies {
    val velocityVersion = rootProject.property("velocity_version").toString()

    implementation(project(":artemis-api"))

    compileOnly("com.velocitypowered:velocity-api:$velocityVersion")
    annotationProcessor("com.velocitypowered:velocity-api:$velocityVersion")
}