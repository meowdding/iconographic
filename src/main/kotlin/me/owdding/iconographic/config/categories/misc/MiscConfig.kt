package me.owdding.iconographic.config.categories.misc

import com.teamresourceful.resourcefulconfig.api.types.options.TranslatableValue
import com.teamresourceful.resourcefulconfigkt.api.CategoryKt
import me.owdding.iconographic.config.AutoTranslated
import me.owdding.iconographic.config.GradientColorOption.Companion.gradientColor
import me.owdding.iconographic.features.ClickFeature
import me.owdding.iconographic.utils.chat.DisplayColor

object MiscConfig : CategoryKt("misc"), AutoTranslated {
    override val translationBase: String = "iconographic.config.misc"
    override val name: TranslatableValue = Translated(translationBase)

    init { autoSeparator("misc") }

    val alignedItemAbility by autoBoolean(false)
    val clickIcons by autoEnum(ClickFeature.Style.REPLACE)
    val enchantedBookNames by autoBoolean(true)
    val skillLevelBar by autoBoolean(true)

    init { autoSeparator("enchantments") }

    val itemEnchants by autoBoolean(true)
    val romanEnchant by autoBoolean(true)
    val smallEnchantText by autoBoolean(true)
    val enchantNameBackground by autoBoolean(false)
    val centerEnchantments by autoBoolean(true)
    val stackingProgress by autoBoolean(true)

    val ultimateEnchantmentColor by gradientColor(DisplayColor.LIGHT_PURPLE)
    val lockedEnchantmentColor by gradientColor(DisplayColor.GRAY)
    val normalEnchantmentColor by gradientColor(DisplayColor.BLUE)
    val maxEnchantmentColor by gradientColor(DisplayColor.GOLD)

    val lockedEnchantmentLevelColor by gradientColor(DisplayColor.GRAY)
    val normalEnchantmentLevelColor by gradientColor(DisplayColor.BLUE)
    val maxEnchantmentLevelColor by gradientColor(DisplayColor.GOLD)
}
