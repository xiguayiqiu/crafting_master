package org.yiqiu.item;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import java.util.List;
import java.util.Random;

public class EffectTool extends Item {
    private static final Random RANDOM = new Random();

    public enum EffectType {
        POSITIVE,   // 正面效果
        NEGATIVE,   // 负面效果
        MIXED       // 混合效果
    }

    // 正面药水效果
    private static final List<Holder<MobEffect>> POSITIVE_EFFECTS = List.of(
        MobEffects.REGENERATION,        // 生命恢复 - 持续恢复生命值
        MobEffects.SPEED,               // 速度 - 移动速度提升
        MobEffects.STRENGTH,            // 力量 - 近战攻击伤害增加
        MobEffects.RESISTANCE,          // 抗性 - 减少受到的伤害
        MobEffects.FIRE_RESISTANCE,     // 防火 - 免疫火焰和岩浆伤害
        MobEffects.HEALTH_BOOST,        // 生命提升 - 增加最大生命值
        MobEffects.ABSORPTION,          // 吸收 - 提供额外的吸收生命值（黄色的心）
        MobEffects.DOLPHINS_GRACE,      // 海豚恩赐 - 水下移动速度大幅提升
        MobEffects.HERO_OF_THE_VILLAGE  // 村庄英雄 - 村民交易价格大幅降低
    );

    // 负面药水效果
    private static final List<Holder<MobEffect>> NEGATIVE_EFFECTS = List.of(
        MobEffects.POISON,              // 中毒 - 持续掉血（不致死）
        MobEffects.WITHER,              // 凋零 - 持续掉血（可致死，心变黑）
        MobEffects.WEAKNESS,            // 虚弱 - 近战攻击伤害降低
        MobEffects.SLOWNESS,            // 缓慢 - 移动速度降低
        MobEffects.MINING_FATIGUE,      // 挖掘疲劳 - 挖掘速度大幅降低
        MobEffects.BLINDNESS,           // 失明 - 视野范围大幅降低
        MobEffects.NAUSEA,              // 反胃 - 视角扭曲晃动
        MobEffects.HUNGER,              // 饥饿 - 饱食度快速下降
        MobEffects.LEVITATION,          // 飘浮 - 无法控制地向上飘浮
        MobEffects.DARKNESS,            // 黑暗 - 视野变暗，难以看清
        MobEffects.UNLUCK,              // 运气不好 - 掉落率降低
        MobEffects.BAD_OMEN,            // 不祥之兆 - 进入村庄触发袭击
        MobEffects.TRIAL_OMEN,          // 试炼预兆 - 进入试炼室触发试炼
        MobEffects.RAID_OMEN,           // 袭击预兆 - 触发袭击事件
        MobEffects.WIND_CHARGED,        // 充风 - 受击击退大幅增加
        MobEffects.OOZING,              // 渗出 - 受击生成 slime
        MobEffects.INFESTED             // 虫蚀 - 受击生成 silverfish
    );

    private final EffectType effectType;
    private final List<ItemDescription> descriptions;
    private final int fireDuration;
    private final int slownessDuration;

    public EffectTool(ToolMaterial material, int damage, float attackSpeed, Properties properties, EffectType effectType, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        super(properties);
        this.effectType = effectType;
        this.descriptions = descriptions != null ? descriptions : List.of();
        this.fireDuration = fireDuration;
        this.slownessDuration = slownessDuration;
    }

    public EffectTool(ToolMaterial material, int damage, float attackSpeed, Properties properties, EffectType effectType, List<ItemDescription> descriptions, int fireDuration) {
        this(material, damage, attackSpeed, properties, effectType, descriptions, fireDuration, 0);
    }

    public EffectTool(ToolMaterial material, int damage, float attackSpeed, Properties properties, EffectType effectType, List<ItemDescription> descriptions) {
        this(material, damage, attackSpeed, properties, effectType, descriptions, 0, 0);
    }

    public EffectTool(ToolMaterial material, int damage, float attackSpeed, Properties properties, EffectType effectType) {
        this(material, damage, attackSpeed, properties, effectType, List.of(), 0, 0);
    }

    public EffectTool(ToolMaterial material, int damage, float attackSpeed, Properties properties) {
        this(material, damage, attackSpeed, properties, EffectType.POSITIVE, List.of(), 0, 0);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        Level level = attacker.level();
        if (!level.isClientSide()) {
            if (attacker instanceof Player player) {
                int effectCount = 1 + RANDOM.nextInt(2);
                List<Holder<MobEffect>> effects = getEffectList();

                for (int i = 0; i < effectCount; i++) {
                    Holder<MobEffect> effect = effects.get(RANDOM.nextInt(effects.size()));
                    int duration = 20 + RANDOM.nextInt(21);
                    int amplifier = RANDOM.nextInt(3);

                    player.addEffect(new MobEffectInstance(effect, duration, amplifier, false, true));
                }
            }

            if (fireDuration > 0) {
                target.setRemainingFireTicks(fireDuration * 20);
            }

            if (slownessDuration > 0) {
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, slownessDuration * 20, 0, false, true));
            }
        }
        super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, java.util.function.Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        if (!descriptions.isEmpty()) {
            for (ItemDescription desc : descriptions) {
                List<Component> tooltipList = new java.util.ArrayList<>();
                desc.addToTooltip(stack, context, display, tooltipList, flag);
                tooltipList.forEach(tooltip);
            }
        }
    }

    private List<Holder<MobEffect>> getEffectList() {
        return switch (effectType) {
            case POSITIVE -> POSITIVE_EFFECTS;
            case NEGATIVE -> NEGATIVE_EFFECTS;
            case MIXED -> {
                List<Holder<MobEffect>> mixed = new java.util.ArrayList<>(POSITIVE_EFFECTS);
                mixed.addAll(NEGATIVE_EFFECTS);
                yield mixed;
            }
        };
    }

    /** 给目标随机施加一个正面药水效果（用于护体剑触发时的特性）。 */
    public static void applyRandomPositiveEffect(LivingEntity entity, int durationTicks) {
        if (entity == null) return;
        Holder<MobEffect> effect = POSITIVE_EFFECTS.get(RANDOM.nextInt(POSITIVE_EFFECTS.size()));
        int amplifier = RANDOM.nextInt(2);
        entity.addEffect(new MobEffectInstance(effect, durationTicks, amplifier, false, true));
    }

    public static EffectTool createPositive(ToolMaterial material, int damage, float attackSpeed, Properties properties) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.POSITIVE, List.of(), 0, 0);
    }

    public static EffectTool createPositive(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.POSITIVE, descriptions, 0, 0);
    }

    public static EffectTool createPositive(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.POSITIVE, descriptions, fireDuration, 0);
    }

    public static EffectTool createPositive(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.POSITIVE, descriptions, fireDuration, slownessDuration);
    }

    public static EffectTool createNegative(ToolMaterial material, int damage, float attackSpeed, Properties properties) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.NEGATIVE, List.of(), 0, 0);
    }

    public static EffectTool createNegative(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.NEGATIVE, descriptions, 0, 0);
    }

    public static EffectTool createNegative(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.NEGATIVE, descriptions, fireDuration, 0);
    }

    public static EffectTool createNegative(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.NEGATIVE, descriptions, fireDuration, slownessDuration);
    }

    public static EffectTool createMixed(ToolMaterial material, int damage, float attackSpeed, Properties properties) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.MIXED, List.of(), 0, 0);
    }

    public static EffectTool createMixed(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.MIXED, descriptions, 0, 0);
    }

    public static EffectTool createMixed(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.MIXED, descriptions, fireDuration, 0);
    }

    public static EffectTool createMixed(ToolMaterial material, int damage, float attackSpeed, Properties properties, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        return new EffectTool(material, damage, attackSpeed, properties, EffectType.MIXED, descriptions, fireDuration, slownessDuration);
    }
}