import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.COMMON
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    compileOnly("org.spongepowered:mixin:0.8.5")
    compileOnly("io.github.llamalad7:mixinextras-common:0.3.5")
    annotationProcessor("io.github.llamalad7:mixinextras-common:0.3.5")

    compileOnly("net.xstopho.resourceconfigapi:resourceconfigapi-common:$resourceConfigApi")
    compileOnly("net.xstopho.resourcelibrary:resourcelibrary-common:$resourceLibrary")
}
