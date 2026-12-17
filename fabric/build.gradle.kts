import net.morthen.gradle.multiloader.api.Loader
import net.morthen.gradle.multiloader.api.ModifierType

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
    modifierType = ModifierType.CLASS_TWEAKER
}

val resourcelibrary = providers.gradleProperty("resourcelibrary").get()
val resoucreconfigapi = providers.gradleProperty("resourceconfigapi").get()

dependencies {
    implementation("com.terraformersmc:modmenu:21.0.0")
    implementation("net.morthen:resourcelibrary-fabric:$resourcelibrary")
    implementation("net.morthen:resourceconfigapi-fabric:$resoucreconfigapi")
}