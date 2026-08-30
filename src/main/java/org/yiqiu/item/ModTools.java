package org.yiqiu.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.yiqiu.Crafting_Master;

import java.util.List;

public class ModTools {
    public static Item registerEffectSword(String name, ToolMaterial material, float damage, float attackSpeed) {
        return registerEffectSword(name, material, damage, attackSpeed, EffectTool.EffectType.POSITIVE, List.of(), 0, 0);
    }

    public static Item registerEffectSword(String name, ToolMaterial material, float damage, float attackSpeed, EffectTool.EffectType effectType) {
        return registerEffectSword(name, material, damage, attackSpeed, effectType, List.of(), 0, 0);
    }

    public static Item registerEffectSword(String name, ToolMaterial material, float damage, float attackSpeed, EffectTool.EffectType effectType, List<ItemDescription> descriptions) {
        return registerEffectSword(name, material, damage, attackSpeed, effectType, descriptions, 0, 0);
    }

    public static Item registerEffectSword(String name, ToolMaterial material, float damage, float attackSpeed, EffectTool.EffectType effectType, List<ItemDescription> descriptions, int fireDuration) {
        return registerEffectSword(name, material, damage, attackSpeed, effectType, descriptions, fireDuration, 0);
    }

    public static Item registerEffectSword(String name, ToolMaterial material, float damage, float attackSpeed, EffectTool.EffectType effectType, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        ResourceKey<Item> key = createItem(name);
        Item.Properties props = new Item.Properties().sword(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty(true));
        Item item;
        switch (effectType) {
            case POSITIVE -> item = EffectTool.createPositive(material, (int)damage, attackSpeed, props, descriptions, fireDuration, slownessDuration);
            case NEGATIVE -> item = EffectTool.createNegative(material, (int)damage, attackSpeed, props, descriptions, fireDuration, slownessDuration);
            case MIXED -> item = EffectTool.createMixed(material, (int)damage, attackSpeed, props, descriptions, fireDuration, slownessDuration);
            default -> item = EffectTool.createPositive(material, (int)damage, attackSpeed, props, descriptions, fireDuration, slownessDuration);
        }
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }
    // 创建物品ResourceKey
    public static ResourceKey<Item> createItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Crafting_Master.MOD_ID, name));
    }

    // 创建方块标签ResourceKey（用于挖掘无效方块）
    public static TagKey<net.minecraft.world.level.block.Block> createBlockTag(String namespace, String path) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(namespace, path));
    }

    // 创建物品标签ResourceKey（用于修复材料）
    public static TagKey<Item> createItemTag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, path));
    }

    // 创建工具材质
    // 耐久、挖掘速度、攻击伤害加成、附魔值、修复材料标签
    // incorrectBlocksForDrops默认使用对应等级的无效方块标签
    public static ToolMaterial createMaterial(String name, int durability, float speed, float attackDamageBonus, int enchantmentValue, TagKey<Item> repairTag) {
        TagKey<net.minecraft.world.level.block.Block> incorrectBlocks = switch (name) {
            case "wood" -> createBlockTag("minecraft", "incorrect_for_wooden_tool");
            case "stone" -> createBlockTag("minecraft", "incorrect_for_stone_tool");
            case "copper" -> createBlockTag("minecraft", "incorrect_for_copper_tool");
            case "iron" -> createBlockTag("minecraft", "incorrect_for_iron_tool");
            case "gold" -> createBlockTag("minecraft", "incorrect_for_gold_tool");
            case "diamond" -> createBlockTag("minecraft", "incorrect_for_diamond_tool");
            case "netherite" -> createBlockTag("minecraft", "incorrect_for_netherite_tool");
            default -> createBlockTag("minecraft", "incorrect_for_diamond_tool");
        };
        return new ToolMaterial(incorrectBlocks, durability, speed, attackDamageBonus, enchantmentValue, repairTag);
    }

    // 注册剑
    // damage: 基础伤害（基础5 + 材质attackDamageBonus - attackSpeed修正后的结果）
    // attackSpeed: 攻击速度（默认-2.4，更快为-2.0，更慢为-3.0）
    public static Item registerSword(String name, ToolMaterial material, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().sword(material, damage, attackSpeed).setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册镐子
    public static Item registerPickaxe(String name, ToolMaterial material, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().pickaxe(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty()));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册斧头
    public static Item registerAxe(String name, ToolMaterial material, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().axe(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty()));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册铲子
    public static Item registerShovel(String name, ToolMaterial material, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().shovel(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty()));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册锄头
    public static Item registerHoe(String name, ToolMaterial material, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().hoe(material, damage, attackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty()));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册通用工具（可自定义挖掘标签）
    public static Item registerTool(String name, ToolMaterial material, TagKey<net.minecraft.world.level.block.Block> blocks, float damage, float attackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().tool(material, blocks, damage, attackSpeed, 1.0f).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty(false)));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册矛
    // 参数：material, attackDamage, attackSpeed, range, sweepDamageRatio, sweepAttackDamage, maxDamage, baseKnockback, maxKnockback, sweepAttackSpeed
    public static Item registerSpear(String name, ToolMaterial material, float attackDamage, float attackSpeed, float range, float sweepDamageRatio, float sweepAttackDamage, float maxDamage, float baseKnockback, float maxKnockback, float sweepAttackSpeed) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(new Item.Properties().spear(material, attackDamage, attackSpeed, range, sweepDamageRatio, sweepAttackDamage, maxDamage, baseKnockback, maxKnockback, sweepAttackSpeed).setId(key)
            .component(ModDataComponents.EXPERIENCE_DATA, ExperienceUpgrade.ExperienceData.empty(true)));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 注册普通物品
    public static Item registerItem(String name, Item.Properties properties) {
        ResourceKey<Item> key = createItem(name);
        Item item = new Item(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    // 为物品属性添加描述（用于EffectTool等自定义物品）
    public static List<ItemDescription> descriptions(ItemDescription... descriptions) {
        return List.of(descriptions);
    }

    // 创建模块化工具材质（基于 MaterialRegistry 统计）
    public static ToolMaterial createModularMaterial(String matId) {
        org.yiqiu.modular.MaterialStats ms = org.yiqiu.modular.MaterialRegistry.get(matId);
        if (ms == null) {
            TagKey<net.minecraft.world.level.block.Block> incorrectBlocks = TagKey.create(
                    Registries.BLOCK,
                    Identifier.fromNamespaceAndPath("minecraft", "incorrect_for_diamond_tool")
            );
            TagKey<Item> repairTag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ingots/iron"));
            return new ToolMaterial(incorrectBlocks, 250, 6.0f, 2.0f, 14, repairTag);
        }
        TagKey<net.minecraft.world.level.block.Block> incorrectBlocks = TagKey.create(
                Registries.BLOCK,
                Identifier.fromNamespaceAndPath("minecraft", "incorrect_for_diamond_tool")
        );
        TagKey<Item> repairTag = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ingots/iron"));
        return new ToolMaterial(incorrectBlocks, ms.headDurability(), ms.headMiningSpeed(), ms.headAttack(), 14, repairTag);
    }
}