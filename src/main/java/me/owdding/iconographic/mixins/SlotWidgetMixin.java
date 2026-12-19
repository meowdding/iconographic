package me.owdding.iconographic.mixins;

//? if >=26.4 {

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import me.owdding.iconographic.Iconographic;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {

    @Shadow
    @Final
    private Slot slot;

    @WrapMethod(method = "extractTooltipForNextRenderPass")
    public void extractTooltip(GuiGraphicsExtractor graphics, Operation<Void> original) {
        var item = slot.getItem();
        Iconographic.extractingItemTooltip = item;
        Iconographic.currentTooltipStyle = item.get(DataComponents.TOOLTIP_STYLE);
        original.call(graphics);
        Iconographic.extractingItemTooltip = null;
        Iconographic.currentTooltipStyle = null;
    }

}//?}
