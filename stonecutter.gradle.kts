import dev.kikugie.stonecutter.build.config.ReplacementContainer

plugins {
    id("dev.kikugie.stonecutter")
    id("fabric-loom") version "1.19-SNAPSHOT" apply false
}

@Suppress("UNCHECKED_CAST")
fun <T> Any?.unsafeCast() : T = this as T


ext["latest"] = stonecutter.vcsVersion.version
stonecutter active "26.4"

stonecutter parameters {
    swaps["mod_version"] = "\"" + property("version") + "\";"
    swaps["minecraft"] = "\"" + node.metadata.version + "\";"

    fun ReplacementContainer.StringReplacementSpec.rename(
        from: String,
        to: String,
        prefix: String? = null
    ) {
        val prefix = prefix?.plus(".") ?: ""
        replace("import $prefix$from;", "import $prefix$to;")
        replace("import $prefix$from as ${to.substringAfterLast('.')}", "import $prefix$to")
    }
    fun ReplacementContainer.StringReplacementSpec.move(
        from: String,
        to: String,
        prefix: String? = null
    ) {
        val prefix = prefix?.plus(".") ?: ""
        replace("$prefix$from".replace('/', '.'), "$prefix$to".replace('/', '.'))
        replace("$prefix$from".replace('.', '/'), "$prefix$to".replace('.', '/'))
    }

    class PackageMover(val fromPackage: String, val toPackage: String) {
        fun ReplacementContainer.StringReplacementSpec.moveRelative(vararg names: String) {
            names.forEach { name ->
                move("$fromPackage.$name", "$toPackage.$name")
            }
        }
        fun ReplacementContainer.StringReplacementSpec.move(vararg relatives: Pair<String, String>) {
            relatives.forEach { (old, new) ->
                move("$fromPackage.$old", "$toPackage.$new")
            }
        }
        fun ReplacementContainer.StringReplacementSpec.moveAndRename(vararg relatives: Pair<String, String>) {
            relatives.forEach { (old, new) ->
                rename("$fromPackage.$old", "$toPackage.$new")
            }
        }
    }

    fun movePackage(from: String, to: String, callback: PackageMover.() -> Unit) = PackageMover(from, to).callback()

    val minecraft = "net.minecraft"
    val blaze3d = "com.mojang.blaze3d"
    val renderpearl = "com.mojang.renderpearl.api"

    replacements {
        string(current.parsed >= "26.4", "gui_extraction") {
            listOf("graphics", "guiGraphics").forEach { graphics ->
                listOf("extractRenderState", "extractBackground", "extractWidgetRenderState", "extractContents").forEach { method ->
                    replace(
                        "override fun $method($graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, partialTicks: Float)",
                        "override fun $method($graphics: GuiGraphicsExtractor)",
                    )
                    replace("$method($graphics, mouseX, mouseY, partialTicks)", "$method($graphics)")
                }
                replace("this, $graphics, mouseX, mouseY", "this, $graphics, $graphics.mouseX(), $graphics.mouseY()")
                replace("{ $graphics, a ->", "{ $graphics ->")
                replace("extractDeferredElements(mouseX, mouseY, partialTicks)", "extractDeferredElements()")
                replace(
                    "GuiGraphicsExtractor $graphics, int mouseX, int mouseY, float partialTicks, CallbackInfo",
                    "GuiGraphicsExtractor $graphics, CallbackInfo",
                )
                replace("GuiGraphicsExtractor $graphics, Slot slot, int x, int y, CallbackInfo", "GuiGraphicsExtractor $graphics, Slot slot, CallbackInfo")
            }
        }

        string(current.parsed >= "26.4") {
            replace("net.minecraft.commands.SharedSuggestionProvider", "net.minecraft.commands.suggestions.SuggestionContext")
            replace("SharedSuggestionProvider", "SuggestionContext")
        }
    }
}
