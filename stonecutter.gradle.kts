plugins {
    id("dev.kikugie.stonecutter")
    id("org.polyfrost.mod.root")
}

stonecutter active "26.4-fabric" /* [SC] DO NOT EDIT */

polyfrost {
    replacements {
        classTweakerNamed()
    }
}

stonecutter parameters {
    replacements {
        string(eval(current.version, ">= 26.4")) {
            replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
            // vanilla calls Java's clamp instead of Mth's, which no longer exists
            replace("Lnet/minecraft/util/Mth;clamp(FFF)F", "Ljava/lang/Math;clamp(FFF)F")
            replace("Lnet/minecraft/util/Mth;clamp(DDD)D", "Ljava/lang/Math;clamp(DDD)D")
        }
    }
}
