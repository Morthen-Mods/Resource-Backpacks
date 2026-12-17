plugins {
    id("net.morthen.gradle.multiloader") version "0.3.0"

    id("net.fabricmc.fabric-loom") version "1.19.3" apply false
    id("net.minecraftforge.gradle") version "7.0.40" apply false
    id("net.neoforged.moddev") version "2.0.148" apply false
}

// Shared settings for every subproject. Mod info and loader versions are read from gradle.properties.
multiloaderSettings {
    // Game directories of all runs live in common/runs
    commonRunDirectory = true

    applyMetadataReplacements(
        listOf("pack.mcmeta", "*.mixins.json", "fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml"),
        mapOf(
            "fabric_api" to fabricApiVersion,
            "fabric_loader" to fabricLoaderVersion,
            "forge_version" to forgeVersion,
            "neoforge_version" to neoforgeVersion,
            "sources_url" to providers.gradleProperty("sources_url"),
            "issues_url" to providers.gradleProperty("issues_url")
        )
    )

    runs {
        register("client") {
            client()
            programArgs("--username", modAuthor.get())
            loadedMods.add(modId)
        }
        register("server") {
            server()
            loadedMods.add(modId)
        }
    }

    // Uploads to CurseForge (curseforge_id) and Modrinth (modrinth_id)
    withModPublish {
        dependencies {
            requires("resource-library", "resource-config-api")
            fabric {
                requires("fabric-api")
                optional("modmenu")
            }
        }
    }
}
