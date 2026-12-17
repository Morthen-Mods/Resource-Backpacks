plugins {
    id("net.morthen.gradle.multiloader") version "0.3.0"

    id("net.fabricmc.fabric-loom") version "1.19.3" apply false
    id("net.minecraftforge.gradle") version "7.0.40" apply false
    id("net.neoforged.moddev") version "2.0.148" apply false
}

subprojects {
    repositories {
        // Older releases of Resource Library and Resource Config API
        maven("https://raw.githubusercontent.com/Stein-N/resources/main/maven")
    }
}

// Shared settings for every subproject. Mod info and loader versions are read from gradle.properties.
multiloaderSettings {
    // Game directories of all runs live in common/runs
    commonRunDirectory = true

    applyMetadataReplacements(
        listOf("pack.mcmeta", "*.mixins.json", "fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml"),
        mapOf(
            "mod_credits" to providers.gradleProperty("mod_credits"),
            "minecraft_version_range" to providers.gradleProperty("minecraft_version_range"),
            "fabric_api_version" to fabricApiVersion,
            "fabric_loader_version" to fabricLoaderVersion,
            "forge_version" to forgeVersion,
            "forge_version_range" to providers.gradleProperty("forge_version_range"),
            "neoforge_version" to neoforgeVersion,
            "resource_config_api" to providers.gradleProperty("resource_config_api"),
            "resource_library" to providers.gradleProperty("resource_library")
        )
    )

    runs {
        register("client") {
            client()
            programArgs("--username", "Dev")
            loadedMods.add(modId)
        }
        register("server") {
            server()
            loadedMods.add(modId)
        }
    }

    // Uploads to CurseForge (curseforge_id) and Modrinth (modrinth_id)
    withModPublish {
        type = BETA

        dependencies {
            requires("resource-library", "resource-config-api")
            fabric {
                requires("fabric-api")
            }
        }
    }
}
