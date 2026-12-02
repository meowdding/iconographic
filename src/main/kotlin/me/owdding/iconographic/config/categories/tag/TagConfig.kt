package me.owdding.iconographic.config.categories.tag

import com.teamresourceful.resourcefulconfig.api.types.options.TranslatableValue
import com.teamresourceful.resourcefulconfigkt.api.CategoryKt
import me.owdding.iconographic.config.AutoTranslated

object TagConfig : CategoryKt("tags"), AutoTranslated {
    override val translationBase: String = "iconographic.config.tags"
    override val name: TranslatableValue = Translated(translationBase)

    init { autoSeparator("general") }
    var rarity by autoBoolean(true)
    var category by autoBoolean(true)
    val categoryModifier by autoBoolean(false)
    val stars by autoBoolean(true)

    init { autoSeparator("items") }
    var breakingPower by autoBoolean(true)
    val furniture by autoBoolean(true)
    val shardId by autoBoolean(true)

    init { autoSeparator("pets") }
    var pet by autoBoolean(true)
    var petCandy by autoBoolean(true)

}
