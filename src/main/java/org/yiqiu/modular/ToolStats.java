package org.yiqiu.modular;

import java.util.List;

/** 聚合后的工具最终属性 + 材料特性。 */
public record ToolStats(
        int durability,
        float miningSpeed,
        int harvestLevel,
        float attackDamage,
        float attackSpeed,
        boolean healsOverTime,
        boolean appliesSlowness,
        int slownessDuration,
        boolean oxidizes,
        boolean increasedDamage,
        boolean causesBleeding,
        int bleedingDuration,
        boolean lightDependentDamage,
        float highLightDamageMult,
        float lowLightDamageMult,
        boolean absorbsDamage,
        boolean appliesWither,
        int witherDuration,
        boolean thorns,
        float thornsDamageRatio
) {
    public static ToolStats basic(int durability, float miningSpeed, int harvestLevel, float attackDamage, float attackSpeed) {
        return new ToolStats(durability, miningSpeed, harvestLevel, attackDamage, attackSpeed,
                false, false, 0, false, false, false, 0, false, 0, 0, false, false, 0, false, 0);
    }
}
