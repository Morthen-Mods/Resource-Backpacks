import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FORGE

    // Forge reads the mixin configs from the jar manifest and the run arguments
    mixins = listOf(
        "$modId.mixins.json"
    )
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")
    implementation("net.sf.jopt-simple:jopt-simple:5.0.4") { version { strictly("5.0.4") } }

    implementation("net.xstopho.resourceconfigapi:resourceconfigapi-forge:$resourceConfigApi") { isTransitive = false }
    implementation("net.xstopho.resourcelibrary:resourcelibrary-forge:$resourceLibrary") { isTransitive = false }
}
