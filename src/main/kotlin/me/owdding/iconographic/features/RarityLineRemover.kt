package me.owdding.iconographic.features

import me.owdding.iconographic.TooltipLine
import me.owdding.iconographic.TooltipLine.Companion.asComponentOrNull
import me.owdding.iconographic.config.categories.tag.TagConfig
import me.owdding.iconographic.system.RegisterFeature
import me.owdding.iconographic.system.Result
import me.owdding.iconographic.system.TooltipFeature
import net.minecraft.world.item.ItemStack
import tech.thatgravyboat.skyblockapi.api.datatype.DataTypes
import tech.thatgravyboat.skyblockapi.utils.text.TextProperties.stripped

@RegisterFeature
data object RarityLineRemover : TooltipFeature() {
    override val enabled: Boolean get() = TagConfig.removeRarityLine
    override val priority: Int = -10

    override fun ItemStack.applies(): Boolean = (DataTypes.SKYBLOCK_ID() != null)

    override fun ItemStack.modifyEntries(list: MutableList<TooltipLine>, previousResult: Result?): Result = withComponentMerger(list) {
        if (!addUntilRarityLine(DataTypes.RARITY() ?: return@withComponentMerger Result.unmodified, isUpgraded = DataTypes.RECOMBOBULATOR() ?: false)) {
            return@withComponentMerger Result.unmodified
        }

        // Only remove the spacer infront off the line if other mods add their own lines at the bottom
        if (originalMerger.index + 1 >= originalMerger.original.size) {
            while (originalMerger.destination.lastOrNull()?.asComponentOrNull()?.stripped?.isBlank() == true) {
                originalMerger.destination.removeLastOrNull()
            }
        }

        if (!canRead()) return@withComponentMerger Result.unmodified
        read()
        Result.modified
    }
}
