package me.owdding.iconographic.mixins;

//? if >= 26.4 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.owdding.iconographic.Iconographic;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {

    @Shadow
    @Final
    private Slot slot;

    @WrapOperation(
        method = "extractTooltipForNextRenderPass",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget;updateTooltip()V"
        )
    )
    public void extractTooltip(SlotWidget instance, Operation<Void> original) {
        var item = slot.getItem();
        Iconographic.extractingItemTooltip = item;
        Iconographic.currentTooltipStyle = item.get(DataComponents.TOOLTIP_STYLE);
        original.call(instance);
        Iconographic.extractingItemTooltip = null;
        Iconographic.currentTooltipStyle = null;
    }

}//?}
