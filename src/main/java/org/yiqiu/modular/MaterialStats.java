package org.yiqiu.modular;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public record MaterialStats(
        int headDurability,
        float headMiningSpeed,
        int headHarvestLevel,
        float headAttack,
        float handleDurabilityMult,
        float handleMiningSpeedMult,
        float handleAttackSpeedMult,
        float handleAttackDamageMult,
        String trait,
        boolean healsOverTime,
        boolean appliesSlowness,
        int slownessDuration,
        boolean lowDurability,
        boolean normalStats,
        boolean oxidizes,
        boolean increasedDamage,
        boolean veryLowDurability,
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
    public static MaterialStats head(int durability, float miningSpeed, int harvestLevel, float attack,
                                     float handleDurMult, float handleSpeedMult, float handleAtkSpeedMult, float handleAtkDmgMult,
                                     String trait,
                                     boolean healsOverTime, boolean appliesSlowness, int slownessDuration,
                                     boolean lowDurability, boolean normalStats, boolean oxidizes,
                                     boolean increasedDamage, boolean veryLowDurability,
                                     boolean causesBleeding, int bleedingDuration,
                                     boolean lightDependentDamage, float highLightDamageMult, float lowLightDamageMult,
                                     boolean absorbsDamage, boolean appliesWither, int witherDuration,
                                     boolean thorns, float thornsDamageRatio) {
        return new MaterialStats(durability, miningSpeed, harvestLevel, attack,
                handleDurMult, handleSpeedMult, handleAtkSpeedMult, handleAtkDmgMult, trait,
                healsOverTime, appliesSlowness, slownessDuration,
                lowDurability, normalStats, oxidizes,
                increasedDamage, veryLowDurability,
                causesBleeding, bleedingDuration,
                lightDependentDamage, highLightDamageMult, lowLightDamageMult,
                absorbsDamage, appliesWither, witherDuration,
                thorns, thornsDamageRatio);
    }
}
