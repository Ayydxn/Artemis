plugins {
    java
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.21"
    id("com.gradleup.shadow") version "9.4.1"
}

dependencies {
    val minecraftVersion = rootProject.property("minecraft_version").toString()
    val paperVersion = rootProject.property("paper_version").toString()

    implementation(project(":artemis-api"))

    paperweight.paperDevBundle("$minecraftVersion-$paperVersion")
}