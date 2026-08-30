package org.yiqiu.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.yiqiu.item.ExperienceUpgrade;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public class TooltipMixin {
    @Inject(at = @At("TAIL"), method = "addDetailsToTooltip")
    private void crafting_master$appendUpgradeTooltip(TooltipContext context, TooltipDisplay display, Player player, TooltipFlag flag, Consumer<Component> tooltip, CallbackInfo ci) {
        ExperienceUpgrade.appendTooltip((ItemStack) (Object) this, tooltip);
    }
}