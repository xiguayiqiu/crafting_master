package org.yiqiu.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.yiqiu.Crafting_Master;
import org.yiqiu.modular.MaterialRegistry;
import org.yiqiu.modular.ToolStats;
import org.yiqiu.modular.ModularStats;
import org.yiqiu.modular.ModularSwordItem;
import org.yiqiu.modular.ModularHarvestToolItem;
import org.yiqiu.modular.ToolDefinitions;

import java.util.List;

public final class ModularToolRegistry {
    private ModularToolRegistry() {}

    public static void initialize() {
        String[] materials = {"wooden", "bone", "cobblestone", "flint", "copper", "iron", "golden", "diamond", "amethyst", "sponge", "witherbone", "coal", "cactus"};

        for (String mat : materials) {
            ToolMaterial material = ModTools.createModularMaterial(mat);

            // Sword: HEAD + HANDLE
            ToolStats swordStats = ModularStats.compute(ToolDefinitions.MODULAR_SWORD, List.of(mat, mat));
            registerSword("modular_sword_" + mat, material, mat, swordStats);

            // Pickaxe: HEAD + HANDLE + EXTRA
            ToolStats pickaxeStats = ModularStats.compute(ToolDefinitions.MODULAR_PICKAXE, List.of(mat, mat, mat));
            registerPickaxe("modular_pickaxe_" + mat, material, mat, pickaxeStats);

            // Axe: HEAD + HANDLE + EXTRA
            ToolStats axeStats = ModularStats.compute(ToolDefinitions.MODULAR_AXE, List.of(mat, mat, mat));
            registerAxe("modular_axe_" + mat, material, mat, axeStats);

            // Shovel: HEAD + HANDLE + EXTRA
            ToolStats shovelStats = ModularStats.compute(ToolDefinitions.MODULAR_SHOVEL, List.of(mat, mat, mat));
            registerShovel("modular_shovel_" + mat, material, mat, shovelStats);

            // Hoe: HEAD + HANDLE + EXTRA
            ToolStats hoeStats = ModularStats.compute(ToolDefinitions.MODULAR_HOE, List.of(mat, mat, mat));
            registerHoe("modular_hoe_" + mat, material, mat, hoeStats);
        }
    }

    private static Item registerSword(String name, ToolMaterial material, String matId, ToolStats stats) {
        ResourceKey<Item> key = ModTools.createItem(name);
        Item item = new ModularSwordItem(
            new Item.Properties().sword(material, stats.attackDamage(), stats.attackSpeed()).setId(key),
            stats
        );
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    private static Item registerPickaxe(String name, ToolMaterial material, String matId, ToolStats stats) {
        ResourceKey<Item> key = ModTools.createItem(name);
        TagKey<net.minecraft.world.level.block.Block> mineableTag = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "mineable/pickaxe"));
        Item item = new ModularHarvestToolItem(
            new Item.Properties().pickaxe(material, stats.attackDamage(), stats.attackSpeed()).setId(key),
            stats,
            mineableTag
        );
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    private static Item registerAxe(String name, ToolMaterial material, String matId, ToolStats stats) {
        ResourceKey<Item> key = ModTools.createItem(name);
        TagKey<net.minecraft.world.level.block.Block> mineableTag = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "mineable/axe"));
        Item item = new ModularHarvestToolItem(
            new Item.Properties().axe(material, stats.attackDamage(), stats.attackSpeed()).setId(key),
            stats,
            mineableTag
        );
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    private static Item registerShovel(String name, ToolMaterial material, String matId, ToolStats stats) {
        ResourceKey<Item> key = ModTools.createItem(name);
        TagKey<net.minecraft.world.level.block.Block> mineableTag = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "mineable/shovel"));
        Item item = new ModularHarvestToolItem(
            new Item.Properties().shovel(material, stats.attackDamage(), stats.attackSpeed()).setId(key),
            stats,
            mineableTag
        );
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    private static Item registerHoe(String name, ToolMaterial material, String matId, ToolStats stats) {
        ResourceKey<Item> key = ModTools.createItem(name);
        TagKey<net.minecraft.world.level.block.Block> mineableTag = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("minecraft", "mineable/hoe"));
        Item item = new ModularHarvestToolItem(
            new Item.Properties().hoe(material, stats.attackDamage(), stats.attackSpeed()).setId(key),
            stats,
            mineableTag
        );
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }
}