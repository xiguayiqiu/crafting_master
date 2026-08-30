package org.yiqiu.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 剑格挡的伤害结算：持剑格挡时减少 25% 伤害（实际承伤 75%）。
 *
 * <p><b>原版格挡流程回顾：</b>
 * 生物受伤入口 {@code LivingEntity.hurtServer} 会先调用
 * {@link LivingEntity#applyItemBlocking}，用返回值作为“被格挡掉的伤害”从总伤害中扣除。
 * 而“是否正在格挡”由 {@link LivingEntity#getItemBlockingWith} 决定：
 * 它要求“使用中”的物品带有 {@code blocks_attacks} 组件。
 *
 * <p><b>本混入做的事情：</b>
 * <ol>
 *   <li>HEAD 注入 {@link LivingEntity#getItemBlockingWith}：剑（无组件）也能被判定为
 *       “正在格挡”，并复用原版的“举盾延迟”（0.25 秒）——延迟内不算格挡；</li>
 *   <li>HEAD 注入 {@link LivingEntity#applyItemBlocking}：为剑计算 25% 的减免量，
 *       判定规则尽量对齐盾牌：正面 ±90° 内、被 {@code bypasses_shield} 绕过的伤害不可挡、
 *       穿透箭不可挡；格挡成功播放盾牌格挡音效，近战命中时轻微击退攻击者。</li>
 * </ol>
 */
@Mixin(LivingEntity.class)
public class SwordDamageBlockingMixin {
    /** 举起剑后真正开始格挡所需的延迟（tick，0.25 秒，与盾牌一致）。 */
    private static final int SWORD_BLOCK_DELAY_TICKS = 5;
    /** 格挡减少的伤害比例（25%）。 */
    private static final float SWORD_BLOCK_REDUCTION = 0.25f;

    /**
     * 让剑进入“正在格挡”状态：HEAD 注入，命中剑标签时直接返回使用中的物品堆叠。
     *
     * <p>原版 {@code getItemBlockingWith} 只认 {@code blocks_attacks} 组件，
     * 剑没有该组件，所以原版会返回 null。这里在 HEAD 提前返回，用与盾牌相同的
     * “已使用时长 &gt;= 延迟”条件来判定剑是否已经举起完成。
     */
    @Inject(method = "getItemBlockingWith", at = @At("HEAD"), cancellable = true)
    private void crafting_master$swordItemBlockingWith(CallbackInfoReturnable<ItemStack> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        // 不在“使用中”状态（未按住右键）时不算格挡
        if (!self.isUsingItem()) return;
        ItemStack using = self.getUseItem();
        // 只处理剑标签物品；盾牌等仍走原版逻辑
        if (!using.is(ItemTags.SWORDS)) return;
        // 已使用时长 = 总时长 - 剩余时长；类比盾牌的 blockDelayTicks 延迟判定
        int elapsed = using.getItem().getUseDuration(using, self) - self.getUseItemRemainingTicks();
        if (elapsed >= SWORD_BLOCK_DELAY_TICKS) {
            cir.setReturnValue(using);
        }
    }

    /**
     * 计算剑格挡减免量：HEAD 注入并提前返回，不执行原版的组件逻辑。
     * 返回值 = 被格挡掉的伤害（原版会把它从总伤害里扣掉）。
     */
    @Inject(method = "applyItemBlocking", at = @At("HEAD"), cancellable = true)
    private void crafting_master$swordApplyBlocking(ServerLevel level, DamageSource source, float amount,
                                                    CallbackInfoReturnable<Float> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        // 必须真的处于“剑格挡”状态才有减免
        ItemStack blocking = self.getItemBlockingWith();
        if (blocking == null || !blocking.is(ItemTags.SWORDS)) return;

        // 无效伤害直接返回 0
        if (amount <= 0.0F) {
            cir.setReturnValue(0.0F);
            return;
        }
        // 会被盾牌绕过的伤害类型（魔法、虚空等）同样绕过剑格挡
        if (source.is(DamageTypeTags.BYPASSES_SHIELD)) {
            cir.setReturnValue(0.0F);
            return;
        }
        // 穿透箭（Piercing）无法被格挡
        if (source.getDirectEntity() instanceof AbstractArrow arrow && arrow.getPierceLevel() > 0) {
            cir.setReturnValue(0.0F);
            return;
        }

        // 水平格挡角度：伤害来源必须在玩家正前方 ±90° 内，否则不算格挡（与原版盾牌一致）。
        // 没有来源位置（如坠落/火焰）时默认角度为 π，即不可格挡。
        double angleRad = Math.PI;
        Vec3 sourcePos = source.getSourcePosition();
        if (sourcePos != null) {
            // 玩家面朝方向的水平单位向量
            Vec3 view = self.calculateViewVector(0.0F, self.getYHeadRot());
            // 伤害来源 → 玩家的水平方向向量
            Vec3 delta = sourcePos.subtract(self.position());
            Vec3 horizontal = new Vec3(delta.x, 0.0, delta.z).normalize();
            // 两个水平单位向量夹角的弧度值
            angleRad = Math.acos(horizontal.dot(view));
        }
        // 角度超过 90°（来自背后/侧面过偏）时不可格挡
        if (angleRad > Math.PI / 2.0) {
            cir.setReturnValue(0.0F);
            return;
        }

        // 减免 25%：被格挡掉的伤害 = 原伤害 × 0.25
        float blocked = Math.min(amount * SWORD_BLOCK_REDUCTION, amount);
        // 播放盾牌格挡音效作为反馈
        self.makeSound(SoundEvents.SHIELD_BLOCK.value());
        // 近战攻击时调用原版 blockUsingItem（击退攻击者），盾牌也有同样的表现；
        // 因该方法是 protected，需通过 LivingEntityAccessor 访问
        if (!source.is(DamageTypeTags.IS_PROJECTILE) && source.getDirectEntity() instanceof LivingEntity attacker) {
            ((LivingEntityAccessor) self).crafting_master$callBlockUsingItem(level, attacker, source, amount);
        }
        cir.setReturnValue(blocked);
    }
}