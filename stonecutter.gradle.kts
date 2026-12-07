plugins {
    id("dev.kikugie.stonecutter")
    id("com.diffplug.spotless") version "8.2.1"
}

stonecutter active "26.3" /* [SC] DO NOT EDIT */

stonecutter tasks {
    order("publishMods")
}

stonecutter parameters {
    replacements {
        // 1.21.11 renamed ResourceLocation to Identifier and moved many classes into subpackages
        string(current.parsed < "1.21.11" && current.parsed > "1.8.9") {
            replace("Identifier", "ResourceLocation")
            replace("net.minecraft.client.renderer.rendertype.RenderType;", "net.minecraft.client.renderer.RenderType;")
            replace("net/minecraft/client/renderer/rendertype/RenderType;", "net/minecraft/client/renderer/RenderType;")
            listOf(
                "client.model.object.equipment.ElytraModel" to "client.model.ElytraModel",
                "client.model.object.skull.SkullModelBase" to "client.model.SkullModelBase",
                "client.model.player.PlayerCapeModel" to "client.model.PlayerCapeModel",
                "client.model.player.PlayerModel" to "client.model.PlayerModel",
                "world.entity.projectile.hurtingprojectile.windcharge.WindCharge" to "world.entity.projectile.windcharge.WindCharge",
                "world.entity.projectile.hurtingprojectile.Fireball" to "world.entity.projectile.Fireball",
                "world.entity.projectile.throwableitemprojectile.ThrownEgg" to "world.entity.projectile.ThrownEgg",
            ).forEach { (new, old) ->
                replace("net.minecraft.$new", "net.minecraft.$old")
                replace("net/minecraft/${new.replace('.', '/')}", "net/minecraft/${old.replace('.', '/')}")
            }
        }

        string(current.parsed >= "26.4-alpha") {
            replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
            // vanilla calls Java's clamp instead of Mth's, which no longer exists
            replace("Lnet/minecraft/util/Mth;clamp(FFF)F", "Ljava/lang/Math;clamp(FFF)F")
        }

        // Mojang mappings are the official names from 26.1 onwards
        string(current.parsed >= "26.1") {
            replace("accessWidener v2 named", "accessWidener v2 official")
        }
    }
}

// Header
spotless {
    val licenseHeader = rootProject.file("HEADER")
    lineEndings = com.diffplug.spotless.LineEnding.UNIX

    java {
        licenseHeaderFile(licenseHeader)
        target("src/**/*.java")
    }

    kotlin {
        licenseHeaderFile(licenseHeader)
        target("src/**/*.kt")
    }
}
