package org.yiqiu.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import static org.yiqiu.item.Moditem.EMERALD_MATERIAL;

import java.util.List;

public class ModSwords {
//    注册绿宝石剑（基础：右键长按护体旋转 + 2秒随机正向效果）
    public static final Item EMERALD_SWORD = registerEmeraldGuardSword(
            "emerald_sword",
            EMERALD_MATERIAL,
            4.0f,
            -2.5f,
            ModTools.descriptions(
                ItemDescription.create("item.crafting_master.emerald_sword.desc", net.minecraft.ChatFormatting.DARK_GREEN)
            )
    );

    // 使用护体机制的绿宝石剑注册（右键长按生成旋转剑）
    private static Item registerEmeraldGuardSword(String name, net.minecraft.world.item.ToolMaterial material,
                                                  float damage, float attackSpeed,
                                                  List<ItemDescription> descriptions) {
        ResourceKey<Item> key = ModTools.createItem(name);
        Item.Properties props = new Item.Properties().sword(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty(true));
        EmeraldGuardSword item = new EmeraldGuardSword(material, (int) damage, attackSpeed, props,
                EffectTool.EffectType.POSITIVE, descriptions, 0, 0);
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }
//  注册绿宝石剑：烈焰
    public static final Item EMERALD_SWORD_BLAZE = ModTools.registerEffectSword(
            "emerald_sword_blaze",
            EMERALD_MATERIAL,
            4.0f,
            -2.5f,
            EffectTool.EffectType.POSITIVE,
            ModTools.descriptions(
                ItemDescription.create("item.crafting_master.emerald_sword_blaze.desc", net.minecraft.ChatFormatting.GOLD)
            ),
            4,
            0
    );
//  注册绿宝石剑：碎骨
    public static final Item EMERALD_SWORD_CRUSHED_BONE = ModTools.registerEffectSword(
            "emerald_sword_crushed_bone",
            EMERALD_MATERIAL,
            4.0f,
            -2.5f,
            EffectTool.EffectType.POSITIVE,
            ModTools.descriptions(
                ItemDescription.create("item.crafting_master.emerald_sword_crushed_bone.desc", net.minecraft.ChatFormatting.DARK_RED)
            ),
            0,
            2
    );

    public static void initialize() {
    }
}