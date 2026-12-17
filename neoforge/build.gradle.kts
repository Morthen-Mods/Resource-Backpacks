import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.NEOFORGE
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

val emi = providers.gradleProperty("emi").get()
val jade = providers.gradleProperty("jade").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    implementation("net.xstopho.resourceconfigapi:resourceconfigapi-neoforge:$resourceConfigApi")
    implementation("net.xstopho.resourcelibrary:resourcelibrary-neoforge:$resourceLibrary")

    implementation("dev.emi:emi-neoforge:$emi")

    // Runtime Mods
    runtimeOnly("maven.modrinth:jade:$jade+neoforge")
}
