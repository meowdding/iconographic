package me.owdding.iconographic.utils.debug

import me.owdding.ktmodules.Module
import tech.thatgravyboat.skyblockapi.api.events.base.Subscription
import tech.thatgravyboat.skyblockapi.api.remote.api.SimpleItemAPI
import tech.thatgravyboat.skyblockapi.helpers.McClient
import tech.thatgravyboat.skyblockapi.utils.extentions.getRawLore
import tech.thatgravyboat.skyblockapi.utils.regex.RegexUtils.match

@Module
object ItemAbilityExport {

    private val abilityRegex = Regex(".*Ability: .+?\\s+(?<key>[A-Z ]+)")

    @Subscription
    private fun onCommand(event: RegisterIconCommandEvent) {
        event.registerDevWithCallback("item_ability") {
            val uniqueAbilityThings = mutableSetOf<String>()
            val abilities = SimpleItemAPI.getAllIds().associateWith { id ->
                id.toItem().getRawLore().filter {
                    abilityRegex.match(it, "key") { [key] ->
                        uniqueAbilityThings.add(key)
                    }
                }
            }.toList()

            McClient.clipboard = buildString {
                append(abilities.distinctBy { it.second }.joinToString("\n"))
                append("\n\n\n")
                append(uniqueAbilityThings.joinToString("\n"))
            }
        }
    }

}
