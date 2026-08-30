package org.yiqiu.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * 暴露 {@link LivingEntity} 中受保护的 {@code blockUsingItem} 方法（访问器模式）。
 *
 * <p><b>为什么需要它：</b>Mixin 注入的方法体是编译在【Mixin 类】里的，而不是编译进
 * {@code LivingEntity}；而 {@code blockUsingItem} 是 {@code LivingEntity} 的
 * protected 方法，且与 Mixin 类不在同一个包，直接调用会编译失败。
 * 通过 {@code @Invoker} 生成一个公开的访问器，运行时由 Mixin 框架把它合并进
 * {@code LivingEntity}，即可在剑格挡时调用原版的“格挡行为”
 * （主要是对近战攻击者产生击退反馈，与盾牌表现一致）。
 */
@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
    /**
     * 调用受保护的 {@code blockUsingItem(ServerLevel, LivingEntity, DamageSource, float)}。
     *
     * @param level   所在服务端世界
     * @param attacker 攻击者（近战）实体
     * @param source  本次伤害来源
     * @param amount  本次伤害数值（原版传入的是格挡前的原始伤害）
     */
    @Invoker("blockUsingItem")
    void crafting_master$callBlockUsingItem(ServerLevel level, LivingEntity attacker, DamageSource source, float amount);
}