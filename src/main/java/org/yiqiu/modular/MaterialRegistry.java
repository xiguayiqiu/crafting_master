package org.yiqiu.modular;

import java.util.HashMap;
import java.util.Map;

/**
 * 材料属性注册表（内置材料）。仿匠魂 MaterialRegistry，但精简为本地静态表。
 */
public final class MaterialRegistry {
    private static final Map<String, MaterialStats> MATERIALS = new HashMap<>();

    private MaterialRegistry() {}

    public static void register(String id, MaterialStats stats) {
        MATERIALS.put(id, stats);
    }

    public static MaterialStats get(String id) {
        return MATERIALS.get(id);
    }

    public static boolean has(String id) {
        return MATERIALS.containsKey(id);
    }

    /** 内置材料（13 种，对应手柄/绑定节/部件）。特殊属性在 MaterialStats 中体现。 */
    public static void init() {
        if (!MATERIALS.isEmpty()) return; // 防止重复注册

        // 木质：大自然的恩赐 -> 通过时间修复耐久
        register("wood", MaterialStats.head(
                40,  2.0f, 0, 2.0f,
                1.0f, 1.0f, 1.10f, 1.00f,
                "§a大自然的恩赐§r：随时间修复耐久",
                true,  false, 0,
                false, false, false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 骨质：碎骨 -> 缓慢效果（剑刃、斧刃：给敌方挂2秒迟缓）
        register("bone", MaterialStats.head(
                90,  3.0f, 1, 3.0f,
                1.1f, 1.0f, 1.00f, 1.10f,
                "§f碎骨§r：剑刃/斧刃击中施加 2 秒迟缓",
                false, true, 40,
                false, false, false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 圆石：劣质 -> 耐久不高
        register("cobblestone", MaterialStats.head(
                60,  4.0f, 1, 2.5f,
                1.0f, 0.9f, 0.90f, 1.15f,
                "§8劣质§r：耐久较低",
                false, false, 0,
                true,  false, false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 燧石：普通 -> 正常属性
        register("flint", MaterialStats.head(
                50,  5.0f, 1, 2.5f,
                0.9f, 1.2f, 1.20f, 1.00f,
                "§e普通§r：标准属性",
                false, false, 0,
                false, true,  false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 铜质：腐朽 -> 随时间氧化
        register("copper", MaterialStats.head(
                140, 5.0f, 1, 2.5f,
                1.3f, 1.0f, 1.00f, 1.10f,
                "§6腐朽§r：随时间氧化",
                false, false, 0,
                false, false, true,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 铁质：锋利 -> 伤害提高
        register("iron", MaterialStats.head(
                250, 6.0f, 2, 3.0f,
                1.5f, 1.0f, 1.00f, 1.20f,
                "§f锋利§r：伤害提高",
                false, false, 0,
                false, false, false,
                true,  false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 金质：奢华 -> 耐久低
        register("gold", MaterialStats.head(
                35, 12.0f, 2, 2.0f,
                0.8f, 1.5f, 1.50f, 0.90f,
                "§e奢华§r：极速但耐久极低",
                false, false, 0,
                false, false, false,
                false, true,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 钻石：流血 -> 攻击到的敌人会随时间扣血持续5秒
        register("diamond", MaterialStats.head(
                900, 8.0f, 3, 4.0f,
                1.8f, 1.0f, 1.00f, 1.30f,
                "§b流血§r：击中造成 5 秒流血",
                false, false, 0,
                false, false, false,
                false, false,
                true,  100,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));

        // 紫水晶：透明 -> 亮度大于10提供巨额伤害，亮度小于10时伤害低刮痧
        register("amethyst", MaterialStats.head(
                300, 7.0f, 3, 3.5f,
                1.4f, 1.1f, 1.10f, 1.20f,
                "§d透明§r：亮度>10 巨额伤害，<10 刮痧",
                false, false, 0,
                false, false, false,
                false, false,
                false, 0,
                true,  3.0f, 0.2f,
                false, false, 0,
                false, 0
        ));

        // 海绵：吸收 -> 吸收伤害
        register("sponge", MaterialStats.head(
                200, 4.0f, 1, 2.0f,
                1.2f, 0.8f, 0.90f, 0.90f,
                "§b吸收§r：承受伤害时吸收部分",
                false, false, 0,
                false, false, false,
                false, false,
                false, 0,
                false, 0, 0,
                true,  false, 0,
                false, 0
        ));

        // 凋零骨：凋零之际 -> 攻击敌人时赋予敌怪凋零效果5秒
        register("witherbone", MaterialStats.head(
                400, 5.5f, 2, 4.5f,
                1.6f, 1.0f, 1.00f, 1.25f,
                "§4凋零之际§r：击中施加 5 秒凋零",
                false, false, 0,
                false, false, false,
                false, false,
                false, 0,
                false, 0, 0,
                false, true, 100,
                false, 0
        ));

        // 仙人掌：荆棘 -> 反伤敌人25%
        register("cactus", MaterialStats.head(
                150, 3.5f, 1, 2.5f,
                1.1f, 0.9f, 1.00f, 1.00f,
                "§2荆棘§r：反弹 25% 伤害",
                false, false, 0,
                false, false, false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                true,  0.25f
        ));

        // 煤炭：未指定，给普通属性
        register("coal", MaterialStats.head(
                100, 4.5f, 1, 2.5f,
                1.0f, 1.0f, 1.00f, 1.00f,
                "§8煤炭§r：基础属性",
                false, false, 0,
                false, true,  false,
                false, false,
                false, 0,
                false, 0, 0,
                false, false, 0,
                false, 0
        ));
    }
}
