plugins {
    id("dev.kikugie.stonecutter")
    id("fabric-loom") version "1.19-SNAPSHOT" apply false
}

@Suppress("UNCHECKED_CAST")
fun <T> Any?.unsafeCast() : T = this as T


ext["latest"] = stonecutter.vcsVersion.version
stonecutter active "26.3"

stonecutter parameters {
    swaps["mod_version"] = "\"" + property("version") + "\";"
    swaps["minecraft"] = "\"" + node.metadata.version + "\";"


}
