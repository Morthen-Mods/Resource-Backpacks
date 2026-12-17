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

val resourcelibrary = providers.gradleProperty("resourcelibrary").get()
val resoucreconfigapi = providers.gradleProperty("resourceconfigapi").get()

dependencies {
    implementation("net.morthen:resourcelibrary-forge:$resourcelibrary")
    implementation("net.morthen:resourceconfigapi-forge:$resoucreconfigapi")
}