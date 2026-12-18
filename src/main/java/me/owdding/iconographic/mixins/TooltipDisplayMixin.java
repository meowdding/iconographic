package me.owdding.iconographic.mixins;

//? if >= 26.4 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// I feel like this isn't the best solution to force-set splitlines to false, but TooltipDisplay is only used on Items so like?
@Mixin(TooltipDisplay.class)
public class TooltipDisplayMixin {
    @ModifyReturnValue(method = "splitLines", at = @At("RETURN"))
    boolean iconographic$modifySplitLines(boolean original) {
        return false; // TODO: option and skyblock check
    }
}//?}
