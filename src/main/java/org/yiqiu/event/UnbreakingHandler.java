package org.yiqiu.event;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.world.item.ItemStack;
import org.yiqiu.item.ExperienceUpgrade;

/**
 * 永不损坏处理：当武器/工具通过满级奖励获得「不毁」后，耐久永不损耗。
 */
public class UnbreakingHandler {
    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, entity) -> {
            if (!level.isClientSide()) {
                repairIfUnbreaking(player.getMainHandItem());
                repairIfUnbreaking(player.getOffhandItem());
            }
        });

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (!level.isClientSide()) {
                repairIfUnbreaking(player.getItemInHand(hand));
            }
            return net.minecraft.world.InteractionResult.PASS;
        });

        net.fabricmc.fabric.api.event.player.UseItemCallback.EVENT.register((player, level, hand) -> {
            repairIfUnbreaking(player.getItemInHand(hand));
            return net.minecraft.world.InteractionResult.PASS;
        });
    }

    private static void repairIfUnbreaking(ItemStack stack) {
        if (!stack.isEmpty() && ExperienceUpgrade.hasUnbreaking(stack)) {
            stack.setDamageValue(0);
        }
    }
}