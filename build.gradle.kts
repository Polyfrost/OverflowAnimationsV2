plugins {
    id("org.polyfrost.mod")
    kotlin("jvm")
}

val isOrnithe = sc.current.project.endsWith("-ornithe")
val modid = polyfrost.prop("mod.id")

polyfrost {
    oneconfig()
    mixinConstraints()
    lint {
        // the name the old YACL config file is moved to, not a translation key
        ignoreLangKeys("overflowanimations.json.yacl")
    }
    modJson {
        onlyOn("fabric") {
            entrypoint("client", "org.polyfrost.overflowanimations.OverflowAnimationsFabricClient", adapter = "kotlin")
            depends("fabric-networking-api-v1")
            depends("fabric-command-api-v2")
            depends("fabric-resource-loader-v0")
        }
        onlyOn("ornithe") {
            entrypoint("client", "org.polyfrost.overflowanimations.legacy.OverflowAnimationsLegacy", adapter = "kotlin")
        }
    }
    publishing {
        displayName = "Release {version} for {minecraft}"
        if (!isOrnithe) {
            modrinth { optional("modmenu") }
            curseforge { optional("modmenu") }
        }
    }
}

repositories {
    maven("https://maven.taumc.org/releases") {
        name = "TauMCCeleritas"
        content { includeGroup("org.embeddedt.celeritas") }
    }
}

dependencies {
    modCompileOnly("maven.modrinth:overflowparticles:${polyfrost.prop("deps.overflowparticles")}") { isTransitive = false }
    if (isOrnithe) {
        val argentum = "dev.rdh:argentum:${polyfrost.prop("deps.argentum")}"
        modCompileOnly(argentum) { isTransitive = false }
        modLocalRuntime(argentum) {
            // dev-only mods its POM leaks, which the production smoke test would otherwise pull in
            exclude(group = "me.djtheredstoner")
            exclude(group = "com.terraformersmc")
            isTransitive = false
        }
        // Minecraft bundles JSpecify from 1.21.11 and JOML from 1.19.3
        compileOnly("org.jspecify:jspecify:1.0.0")
        compileOnly("org.joml:joml:1.10.5")
        localRuntime("org.joml:joml:1.10.5")
        // Argentum's jar-in-jar isn't loaded from dev dependencies, and Loom only puts localRuntime on the client run
        val celeritas = "org.embeddedt.celeritas:celeritas-common:${polyfrost.prop("deps.celeritas")}"
        localRuntime(celeritas)
        testRuntimeOnly(celeritas)
    }
}

sourceSets.main {
    for (sources in listOf(java, kotlin)) {
        if (isOrnithe) {
            sources.include(
                "org/polyfrost/overflowanimations/config/**",
                "org/polyfrost/overflowanimations/handler/config/**",
                "org/polyfrost/overflowanimations/handler/compatibility/Mods.kt",
                "org/polyfrost/overflowanimations/handler/compatibility/OverflowParticlesCompat.kt",
                "org/polyfrost/overflowanimations/handler/networking/ApolloCombat.kt",
                "org/polyfrost/overflowanimations/util/enums/**",
                "org/polyfrost/overflowanimations/util/config/GeneralConfigUtil.kt",
                "org/polyfrost/overflowanimations/OverflowAnimations.kt",
                "org/polyfrost/overflowanimations/OverflowAnimationsConstants.kt",
                "org/polyfrost/overflowanimations/legacy/**",
                "org/polyfrost/overflowanimations/mixins/legacy/**",
            )
        } else {
            sources.exclude("org/polyfrost/overflowanimations/legacy/**", "org/polyfrost/overflowanimations/mixins/legacy/**")
        }
    }
}

tasks.processResources {
    if (isOrnithe) {
        exclude("resourcepacks/**", "assets/$modid/shaders/**", "assets/$modid/items/**", "assets/$modid/models/**", "assets/$modid/textures/item/**", "assets/$modid/textures/misc/enchanted_glint_legacy_armor.png*")
    } else {
        // copies of the modern vanilla glint for 1.8.9
        exclude("assets/$modid/textures/misc/enchanted_glint_item.png*", "assets/$modid/textures/misc/enchanted_glint_armor.png*")
    }
}
