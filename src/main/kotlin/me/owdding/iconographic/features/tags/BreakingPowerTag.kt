package me.owdding.iconographic.features.tags

import me.owdding.iconographic.TooltipLine
import me.owdding.iconographic.config.categories.tag.TagConfig
import me.owdding.iconographic.system.RegisterFeature
import me.owdding.iconographic.system.Result
import me.owdding.iconographic.system.TooltipFeatureWithContext
import me.owdding.iconographic.system.TooltipTag
import me.owdding.iconographic.utils.RemoteStrings
import me.owdding.iconographic.utils.chat.DisplayColor
import me.owdding.lib.utils.strings.StringGroup.Companion.resolve
import net.minecraft.world.item.ItemStack
import tech.thatgravyboat.skyblockapi.utils.text.TextProperties.stripped
import java.util.concurrent.atomic.AtomicInteger

@RegisterFeature
data object BreakingPowerTag : TooltipFeatureWithContext<AtomicInteger>() {
    override val enabled: Boolean get() = TagConfig.breakingPower
    override fun createContext(): AtomicInteger = AtomicInteger(-1)
    override val priority: Int = 2

    private val breakingPower by RemoteStrings.resolve().regex("(?i)Breaking Power (\\d+)")

    context(context: AtomicInteger)
    override fun ItemStack.rightTags(): List<TooltipTag> {
        val breakingPower = context.get()
        if (breakingPower == -1) {
            return emptyList()
        }

        return listOf(TooltipTag.literal("\uE005 $breakingPower", DisplayColor.DARK_GREEN))
    }


    context(context: AtomicInteger)
    override fun ItemStack.modifyEntries(list: MutableList<TooltipLine>, previousResult: Result?): Result = withComponentMerger(list) {
        if (!hasNext { it.stripped.lowercase().matches(breakingPower) }) return@withComponentMerger Result.modified
        addUntil { it.stripped.lowercase().matches(breakingPower) }
        if (!canRead()) return@withComponentMerger Result.unmodified
        val line = read()
        val breakingPower = line.stripped.replace(breakingPower, "$1").toInt()

        skipSpace()

        context.set(breakingPower)

        Result.modified
    }
}
