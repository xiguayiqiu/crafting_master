package org.yiqiu.event;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.yiqiu.item.ExperienceUpgrade;

public class ExperienceEvents {
    public static void register() {
        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((level, attacker, killed, source) -> {
            if (!level.isClientSide() && killed instanceof LivingEntity target) {
                Player player = null;
                if (attacker instanceof Player p) {
                    player = p;
                } else if (source.getEntity() instanceof Player p) {
                    player = p;
                }
                if (player != null) {
                    ItemStack stack = player.getMainHandItem();
                    ExperienceUpgrade.onEntityKilled(stack, target, player);
                }
            }
        });

        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, entity) -> {
            if (!level.isClientSide()) {
                ItemStack stack = player.getMainHandItem();
                if (stack.isEmpty()) return true;
                ExperienceUpgrade.onBlockBroken(stack, state, level, player);
            }
            return true;
        });

        UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
            if (!level.isClientSide()) {
                ItemStack stack = player.getItemInHand(hand);
                BlockState state = level.getBlockState(hitResult.getBlockPos());
                if (state.is(Blocks.FARMLAND)) {
                    ExperienceUpgrade.onFarmlandTilled(stack, level, player);
                }
            }
            return InteractionResult.PASS;
        });
    }
}