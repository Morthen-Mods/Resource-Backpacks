import net.morthen.gradle.multiloader.api.Loader
import net.morthen.gradle.multiloader.api.ModifierType

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
    modifierType = ModifierType.ACCESS_WIDENER
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val resourceConfigApi = providers.gradleProperty("resource_config_api").get()

val emi = providers.gradleProperty("emi").get()
val jade = providers.gradleProperty("jade").get()
val modMenu = providers.gradleProperty("mod_menu").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    multiImplementation("net.xstopho.resourceconfigapi:resourceconfigapi-fabric:$resourceConfigApi")
    multiImplementation("net.xstopho.resourcelibrary:resourcelibrary-fabric:$resourceLibrary")

    multiImplementation("dev.emi:emi-fabric:$emi")

    // Runtime Mods
    multiRuntimeOnly("maven.modrinth:modmenu:$modMenu")
    multiRuntimeOnly("maven.modrinth:jade:$jade+fabric")
}
