import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.DATAGEN
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    implementation("net.xstopho.resourceconfigapi:resourceconfigapi-neoforge:$resourceConfigApi")
    implementation("net.xstopho.resourcelibrary:resourcelibrary-neoforge:$resourceLibrary")
}
