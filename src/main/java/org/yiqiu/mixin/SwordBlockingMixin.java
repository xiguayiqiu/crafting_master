package org.yiqiu.mixin;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 让所有剑（包括原版剑，即 {@code #minecraft:swords} 标签内的物品）右键即可格挡。
 *
 * <p><b>为什么需要混入这些方法：</b>原版 26.2 的“使用物品/格挡”是数据驱动机制——
 * 只有当物品带有 {@code minecraft:blocks_attacks} 组件时，{@link Item#use}
 * 才会进入格挡流程。剑（含原版剑）默认没有该组件，右键没有任何反应。
 * 为了不逐个物品改数据，这里对 {@link Item} 基类的三个方法做 HEAD 注入，
 * 凡是命中 {@code #minecraft:swords} 标签的物品，一律按“格挡型物品”处理：
 * <ol>
 *   <li>{@link #crafting_master$swordUse}：右键时进入“使用中”状态（举起格挡）；</li>
 *   <li>{@link #crafting_master$swordUseAnimation}：使用动画显示为格挡（BLOCK），
 *       否则玩家不会摆出格挡姿势；</li>
 *   <li>{@link #crafting_master$swordUseDuration}：使用持续时间为无限（72000 tick），
 *       否则“使用中”状态会在下一个 tick 立刻结束，格挡无法持续。</li>
 * </ol>
 *
 * <p>“是否正在格挡”的判定与 25% 伤害减免见 {@link SwordDamageBlockingMixin}。
 *
 * <p>注：这三个方法都是 {@link Item} 的基类方法，仅对“未覆写它们的物品”生效；
 * 盾牌等自带 {@code blocks_attacks} 组件的物品不在剑标签内，仍走原版流程，互不影响。
 */
@Mixin(Item.class)
public class SwordBlockingMixin {
    /** 剑的“使用中”持续时长（72000 tick ≈ 1 小时，实际可视为无限）。 */
    private static final int SWORD_USE_DURATION = 72000;

    /**
     * 右键格挡入口：对基类 {@link Item#use} 做 HEAD 注入。
     * 当玩家手持剑右键时，替代原版逻辑直接返回 CONSUME 并开始“使用物品”。
     */
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void crafting_master$swordUse(Level level, Player player, InteractionHand hand,
                                          CallbackInfoReturnable<InteractionResult> cir) {
        // 仅对 #minecraft:swords 标签内的物品生效，其他物品继续走原版 use 逻辑
        if (player.getItemInHand(hand).is(ItemTags.SWORDS)) {
            // startUsingItem：让玩家进入“使用中”状态（客户端/服务端一致）
            player.startUsingItem(hand);
            // CONSUME：表示该右键被“消耗”，不会再触发其他交互
            cir.setReturnValue(InteractionResult.CONSUME);
        }
    }

    /**
     * 格挡姿势：对基类 {@link Item#getUseAnimation} 做 HEAD 注入。
     * 返回 BLOCK 后，客户端会把玩家的手臂渲染成举剑格挡姿势。
     */
    @Inject(method = "getUseAnimation", at = @At("HEAD"), cancellable = true)
    private void crafting_master$swordUseAnimation(ItemStack stack,
                                                   CallbackInfoReturnable<ItemUseAnimation> cir) {
        if (stack.is(ItemTags.SWORDS)) {
            cir.setReturnValue(ItemUseAnimation.BLOCK);
        }
    }

    /**
     * 使用时长：对基类 {@link Item#getUseDuration} 做 HEAD 注入。
     * “使用中”状态会按此数值递减倒计时，为 0 时自动结束使用，
     * 因此必须给剑一个很大的值，格挡才能一直保持到松开右键。
     */
    @Inject(method = "getUseDuration", at = @At("HEAD"), cancellable = true)
    private void crafting_master$swordUseDuration(ItemStack stack, LivingEntity entity,
                                                  CallbackInfoReturnable<Integer> cir) {
        if (stack.is(ItemTags.SWORDS)) {
            cir.setReturnValue(SWORD_USE_DURATION);
        }
    }
}