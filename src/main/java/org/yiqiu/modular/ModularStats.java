package org.yiqiu.modular;

import java.util.ArrayList;
import java.util.List;

/**
 * 属性聚合算法（仿匠魂 MeleeHarvestToolStatsBuilder）。
 * 规则：
 *   - HEAD 部件的属性在同类间取算术平均（耐久/速度/攻击/等级）
 *   - HANDLE 部件的属性作为乘性修正（耐久乘数、速度乘数、攻速乘数、攻击乘数）
 *   - 采矿等级取所有 HEAD 的最大值（不乘）
 *   - 最终攻击 = head 攻击平均 * handle 攻击乘数；攻速 = 工具基础攻速 * handle 攻速乘数
 *   - 材料特性：任一材料拥有该特性即触发（或取最大值/累加）
 */
public final class ModularStats {
    private ModularStats() {}

    public static ToolStats compute(ToolDefinition def, List<String> materialIds) {
        List<MaterialStats> heads = new ArrayList<>();
        List<MaterialStats> handles = new ArrayList<>();
        List<MaterialStats> extras = new ArrayList<>();
        int idx = 0;
        for (PartRequirement req : def.getParts()) {
            String matId = idx < materialIds.size() ? materialIds.get(idx) : null;
            idx++;
            if (matId == null) continue;
            MaterialStats ms = MaterialRegistry.get(matId);
            if (ms == null) continue;
            switch (req.partType()) {
                case HEAD -> heads.add(ms);
                case HANDLE -> handles.add(ms);
                case EXTRA -> extras.add(ms);
            }
        }

        int headDurSum = 0, headDurN = 0, headLvlMax = 0, headLvlSet = 0;
        float headSpdSum = 0, headAtkSum = 0;
        for (MaterialStats m : heads) {
            headDurSum += m.headDurability(); headDurN++;
            headSpdSum += m.headMiningSpeed();
            headAtkSum += m.headAttack();
            if (headLvlSet == 0 || m.headHarvestLevel() > headLvlMax) headLvlMax = m.headHarvestLevel();
            headLvlSet = 1;
        }
        float hd = headDurN > 0 ? (float) headDurSum / headDurN : 0;
        float hs = headDurN > 0 ? headSpdSum / headDurN : 0;
        float ha = headDurN > 0 ? headAtkSum / headDurN : 0;

        int hn = 0; float hdur = 0, hspd = 0, hatkspd = 0, hatkdmg = 0;
        for (MaterialStats m : handles) {
            hn++;
            hdur += m.handleDurabilityMult();
            hspd += m.handleMiningSpeedMult();
            hatkspd += m.handleAttackSpeedMult();
            hatkdmg += m.handleAttackDamageMult();
        }
        float hdurA = hn > 0 ? hdur / hn : 1;
        float hspdA = hn > 0 ? hspd / hn : 1;
        float hatkspdA = hn > 0 ? hatkspd / hn : 1;
        float hatkdmgA = hn > 0 ? hatkdmg / hn : 1;

        // EXTRA（绑定）部件：提升少量耐久（仿匠魂 binding 的加成），并轻微提升攻击/速度
        int extraDurSum = 0, extraN = 0;
        for (MaterialStats m : extras) {
            extraDurSum += m.headDurability(); extraN++;
            hatkdmgA += m.handleAttackDamageMult() * 0.05f;
            hatkspdA += m.handleAttackSpeedMult() * 0.05f;
        }
        float extraDurBonus = extraN > 0 ? (float) extraDurSum / extraN * 0.15f : 0;

        int durability = Math.max(1, (int) (hd * hdurA) + (int) extraDurBonus);
        float miningSpeed = hs * hspdA;
        int harvestLevel = headLvlMax;
        float attackDamage = ha * hatkdmgA;
        float attackSpeed = def.getBaseAttackSpeed() * hatkspdA;

        // 聚合材料特性：任一材料拥有即为 true；数值型取最大
        boolean healsOverTime = any(MaterialStats::healsOverTime, heads, handles, extras);
        boolean appliesSlowness = any(MaterialStats::appliesSlowness, heads, handles, extras);
        int slownessDuration = max(MaterialStats::slownessDuration, heads, handles, extras);
        boolean oxidizes = any(MaterialStats::oxidizes, heads, handles, extras);
        boolean increasedDamage = any(MaterialStats::increasedDamage, heads, handles, extras);
        boolean causesBleeding = any(MaterialStats::causesBleeding, heads, handles, extras);
        int bleedingDuration = max(MaterialStats::bleedingDuration, heads, handles, extras);
        boolean lightDependentDamage = any(MaterialStats::lightDependentDamage, heads, handles, extras);
        float highLightDamageMult = maxFloat(MaterialStats::highLightDamageMult, heads, handles, extras);
        float lowLightDamageMult = maxFloat(MaterialStats::lowLightDamageMult, heads, handles, extras);
        boolean absorbsDamage = any(MaterialStats::absorbsDamage, heads, handles, extras);
        boolean appliesWither = any(MaterialStats::appliesWither, heads, handles, extras);
        int witherDuration = max(MaterialStats::witherDuration, heads, handles, extras);
        boolean thorns = any(MaterialStats::thorns, heads, handles, extras);
        float thornsDamageRatio = maxFloat(MaterialStats::thornsDamageRatio, heads, handles, extras);

        return new ToolStats(
                durability, miningSpeed, harvestLevel, attackDamage, attackSpeed,
                healsOverTime, appliesSlowness, slownessDuration,
                oxidizes, increasedDamage,
                causesBleeding, bleedingDuration,
                lightDependentDamage, highLightDamageMult, lowLightDamageMult,
                absorbsDamage, appliesWither, witherDuration,
                thorns, thornsDamageRatio
        );
    }

    private static <T> boolean any(java.util.function.Function<MaterialStats, Boolean> getter, List<MaterialStats>... lists) {
        for (List<MaterialStats> list : lists) {
            for (MaterialStats m : list) {
                if (Boolean.TRUE.equals(getter.apply(m))) return true;
            }
        }
        return false;
    }

    private static int max(java.util.function.Function<MaterialStats, Integer> getter, List<MaterialStats>... lists) {
        int max = 0;
        for (List<MaterialStats> list : lists) {
            for (MaterialStats m : list) {
                int v = getter.apply(m);
                if (v > max) max = v;
            }
        }
        return max;
    }

    private static float maxFloat(java.util.function.Function<MaterialStats, Float> getter, List<MaterialStats>... lists) {
        float max = 0;
        for (List<MaterialStats> list : lists) {
            for (MaterialStats m : list) {
                float v = getter.apply(m);
                if (v > max) max = v;
            }
        }
        return max;
    }
}
