import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.NEOFORGE
}

val resourcelibrary = providers.gradleProperty("resourcelibrary").get()
val resoucreconfigapi = providers.gradleProperty("resourceconfigapi").get()

dependencies {
    implementation("net.morthen:resourcelibrary-neoforge:$resourcelibrary")
    implementation("net.morthen:resourceconfigapi-neoforge:$resoucreconfigapi")
}