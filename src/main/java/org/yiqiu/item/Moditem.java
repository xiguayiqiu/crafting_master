package org.yiqiu.item;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.yiqiu.Crafting_Master;

public class Moditem {
    public static final TagKey<Item> EMERALD_SWORD_REPAIR = ModTools.createItemTag(Crafting_Master.MOD_ID, "repairs_emerald_sword");
//    public static final TagKey<Item> EMERALD_AXE_REPAIR = ModTools.createItemTag(Crafting_Master.MOD_ID,"repairs_emerald_axe");
    public static final ToolMaterial EMERALD_MATERIAL = ModTools.createMaterial(
            "diamond",
            600,
            8.0f,
            3.5f,
            10,
            EMERALD_SWORD_REPAIR
    );

    public static final Item SKULL_CORE = ModTools.registerItem("skull_core", new Item.Properties());
    public static final Item WITHERBONE = ModTools.registerItem("witherbone", new Item.Properties());
    public static final Item MOLD_CORE = ModTools.registerItem("mold_core",new Item.Properties());
    public static final Item SWORD_BLADE_MOLD = ModTools.registerItem("sword_blade_mold",new Item.Properties());
    public static final Item WIDE_GUARD_MOLD = ModTools.registerItem("wide_guard_mold", new Item.Properties());
    public static final Item TOOL_HANDLE_MOLD = ModTools.registerItem("tool_handle_mold",new Item.Properties());
    public static final Item AXE_HANDLE_MOLD = ModTools.registerItem("axe_handle_mold",new Item.Properties());
    public static final Item BINDING_MOLD = ModTools.registerItem("binding_mold",new Item.Properties());
    public static final Item PICKAXE_HEAD_MOLD = ModTools.registerItem("pickaxe_head_mold",new Item.Properties());
    public static final Item SHOVEL_HEAD_MOLD = ModTools.registerItem("shovel_head_mold",new Item.Properties());
    public static final Item HOE_HEAD_MOLD = ModTools.registerItem("hoe_head_mold",new Item.Properties());
//  注册护甲模具
    public static final Item ARMOR_MOLD = ModTools.registerItem("armor_mold",new Item.Properties());
//  注册护腿模具
    public static final Item LEGGINGS_MOLD = ModTools.registerItem("leggings_mold",new Item.Properties());
//  注册头盔模具
    public static final Item HELMET_MOLD = ModTools.registerItem("helmet_mold",new Item.Properties());
//  注册鞋子模具
    public static final Item BOOTS_MOLD = ModTools.registerItem("boots_mold",new Item.Properties());
//  注册空白模具
    public static final Item BLANK_MOLD = ModTools.registerItem("blank_mold",new Item.Properties());
//  注册木质手柄
    public static final Item WOODEN_HANDLE = ModTools.registerItem("wooden_handle",new Item.Properties());
//  注册骨质手柄
    public static final Item BONE_HANDLE = ModTools.registerItem("bone_handle",new Item.Properties());
//  注册金质手柄
    public static final Item GOLDEN_HANDLE = ModTools.registerItem("golden_handle",new Item.Properties());
//  注册钻石手柄
    public static final Item DIAMOND_HANDLE = ModTools.registerItem("diamond_handle",new Item.Properties());
//  注册圆石手柄cobblestone_handle
    public static final Item COBBLESTONE_HANDLE = ModTools.registerItem("cobblestone_handle",new Item.Properties());
//  注册燧石手柄flint_handle
    public static final Item FLINT_HANDLE = ModTools.registerItem("flint_handle",new Item.Properties());
//  注册铜质手柄
    public static final Item COPPER_HANDLE = ModTools.registerItem("copper_handle",new Item.Properties());
//  注册铁质手柄
    public static final Item IRON_HANDLE = ModTools.registerItem("iron_handle",new Item.Properties());
//  注册仙人掌手柄
    public static final Item CACUTS_HANDLE = ModTools.registerItem("cactus_handle",new Item.Properties());
//  注册海绵手柄
    public static final Item SPONGE_HANDLE = ModTools.registerItem("sponge_handle",new Item.Properties());
//  注册紫水晶手柄
    public static final Item AMETHYST_HANDLE = ModTools.registerItem("amethyst_handle",new Item.Properties());
//  注册凋零手柄
    public static final Item WITHERBONE_HANDLE = ModTools.registerItem("witherbone_handle",new Item.Properties());
//  注册煤炭手柄
    public static final Item COAL_HANDLE = ModTools.registerItem("coal_handle",new Item.Properties());
//  注册木质绑定节
    public static final Item WOODEN_BINDING = ModTools.registerItem("wooden_binding",new Item.Properties());
//  注册骨质绑定节
    public static final Item BONE_BINDING = ModTools.registerItem("bone_binding",new Item.Properties());
//  注册圆石绑定节
    public static final Item COBBLESTONE_BINDING = ModTools.registerItem("cobblestone_binding",new Item.Properties());
//  注册燧石绑定节
    public static final Item FLINT_BINDING = ModTools.registerItem("flint_binding",new Item.Properties());
//  注册铜质绑定节
    public static final Item COPPER_BINDING = ModTools.registerItem("copper_binding",new Item.Properties());
//  注册铁质绑定节
    public static final Item IRON_BINDING = ModTools.registerItem("iron_binding",new Item.Properties());
//  注册金质绑定节
    public static final Item GOLDEN_BINDING = ModTools.registerItem("golden_binding",new Item.Properties());
//  注册钻石绑定节
    public static final Item DIAMOND_BINDING = ModTools.registerItem("diamond_binding",new Item.Properties());
//  注册海绵绑定节
    public static final Item SPONGE_BINDING = ModTools.registerItem("sponge_binding",new Item.Properties());
//  注册紫水晶绑定节
    public static final Item AMETHYST_BINDING = ModTools.registerItem("amethyst_binding",new Item.Properties());
//  注册凋零绑定节
    public static final Item WITHERBONE_BINDING = ModTools.registerItem("witherbone_binding",new Item.Properties());
//  注册煤炭绑定节
    public static final Item COAL_BINDING = ModTools.registerItem("coal_binding",new Item.Properties());
//  注册仙人掌绑定节
    public static final Item CACTUS_BINDING = ModTools.registerItem("cactus_binding",new Item.Properties());
    public static final Item WOODEN_CROSSGUARD = ModTools.registerItem("wooden_crossguard",new Item.Properties());
    public static final Item BONE_CROSSGUARD = ModTools.registerItem("bone_crossguard",new Item.Properties());
    public static final Item COBBLESTONE_CROSSGUARD = ModTools.registerItem("cobblestone_crossguard",new Item.Properties());
    public static final Item FLINT_CROSSGUARD = ModTools.registerItem("flint_crossguard",new Item.Properties());
    public static final Item COPPER_CROSSGUARD = ModTools.registerItem("copper_crossguard",new Item.Properties());
    public static final Item IRON_CROSSGUARD = ModTools.registerItem("iron_crossguard",new Item.Properties());
    public static final Item GOLDEN_CROSSGUARD = ModTools.registerItem("golden_crossguard",new Item.Properties());
    public static final Item DIAMOND_CROSSGUARD = ModTools.registerItem("diamond_crossguard",new Item.Properties());
    public static final Item AMETHYST_CROSSGUARD = ModTools.registerItem("amethyst_crossguard",new Item.Properties());
    public static final Item SPONGE_CROSSGUARD = ModTools.registerItem("sponge_crossguard",new Item.Properties());
    public static final Item WITHERBONE_CROSSGUARD = ModTools.registerItem("witherbone_crossguard",new Item.Properties());
    public static final Item COAL_CROSSGUARD = ModTools.registerItem("coal_crossguard",new Item.Properties());
    public static final Item CACTUS_CROSSGUARD = ModTools.registerItem("cactus_crossguard",new Item.Properties());
//  注册骨质镐头
    public static final Item BONE_PICKAXE_HEAD = ModTools.registerItem("bone_pickaxe_head",new Item.Properties());
//  注册圆石镐头
    public static final Item COBBLESTONE_PICKAXE_HEAD = ModTools.registerItem("cobblestone_pickaxe_head",new Item.Properties());
//  注册燧石镐头
    public static final Item FLINT_PICKAXE_HEAD = ModTools.registerItem("flint_pickaxe_head",new Item.Properties());
//  注册铜质镐头
    public static final Item COPPER_PICKAXE_HEAD = ModTools.registerItem("copper_pickaxe_head",new Item.Properties());
//  注册铁质镐头
    public static final Item IRON_PICKAXE_HEAD = ModTools.registerItem("iron_pickaxe_head",new Item.Properties());
//  注册金质镐头
    public static final Item GOLDEN_PICKAXE_HEAD = ModTools.registerItem("golden_pickaxe_head",new Item.Properties());
//  注册钻石镐头
    public static final Item DIAMOND_PICKAXE_HEAD = ModTools.registerItem("diamond_pickaxe_head",new Item.Properties());
//  注册紫水晶镐头
    public static final Item AMETHYST_PICKAXE_HEAD = ModTools.registerItem("amethyst_pickaxe_head",new Item.Properties());
//  注册海绵镐头
    public static final Item SPONGE_PICKAXE_HEAD = ModTools.registerItem("sponge_pickaxe_head",new Item.Properties());
//  注册凋零镐头
    public static final Item WITHERBONE_PICKAXE_HEAD = ModTools.registerItem("witherbone_pickaxe_head",new Item.Properties());
//  注册煤炭镐头
    public static final Item COAL_PICKAXE_HEAD = ModTools.registerItem("coal_pickaxe_head",new Item.Properties());
//  注册仙人掌镐头
    public static final Item CACTUS_PICKAXE_HEAD = ModTools.registerItem("cactus_pickaxe_head",new Item.Properties());
//  注册木质镐头
    public static final Item WOODEN_PICKAXE_HEAD = ModTools.registerItem("wooden_pickaxe_head",new Item.Properties());
//  注册木质锹头
    public static final Item WOODEN_SHOVEL_HEAD = ModTools.registerItem("wooden_shovel_head",new Item.Properties());
//  注册骨质锹头
    public static final Item BONE_SHOVEL_HEAD = ModTools.registerItem("bone_shovel_head",new Item.Properties());
//  注册圆石锹头
    public static final Item COBBLESTONE_SHOVEL_HEAD = ModTools.registerItem("cobblestone_shovel_head",new Item.Properties());
//  注册燧石锹头
    public static final Item FLINT_SHOVEL_HEAD = ModTools.registerItem("flint_shovel_head",new Item.Properties());
//  注册铜质锹头
    public static final Item COPPER_SHOVEL_HEAD = ModTools.registerItem("copper_shovel_head",new Item.Properties());
//  注册铁质锹头
    public static final Item IRON_SHOVEL_HEAD = ModTools.registerItem("iron_shovel_head",new Item.Properties());
//  注册金质锹头
    public static final Item GOLDEN_SHOVEL_HEAD = ModTools.registerItem("golden_shovel_head",new Item.Properties());
//  注册钻石锹头
    public static final Item DIAMOND_SHOVEL_HEAD = ModTools.registerItem("diamond_shovel_head",new Item.Properties());
//  注册紫水晶锹头
    public static final Item AMETHYST_SHOVEL_HEAD = ModTools.registerItem("amethyst_shovel_head",new Item.Properties());
//  注册海绵锹头
    public static final Item SPONGE_SHOVEL_HEAD = ModTools.registerItem("sponge_shovel_head",new Item.Properties());
//  注册凋零锹头
    public static final Item WITHERBONE_SHOVEL_HEAD = ModTools.registerItem("witherbone_shovel_head",new Item.Properties());
//  注册煤炭锹头
    public static final Item COAL_SHOVEL_HEAD = ModTools.registerItem("coal_shovel_head",new Item.Properties());
//  注册仙人掌锹头
    public static final Item CACTUS_SHOVEL_HEAD = ModTools.registerItem("cactus_shovel_head",new Item.Properties());
//  注册木质斧头
    public static final Item WOODEN_AXE_HEAD = ModTools.registerItem("wooden_axe_head",new Item.Properties());
//  注册骨质斧头
    public static final Item BONE_AXE_HEAD = ModTools.registerItem("bone_axe_head",new Item.Properties());
//  注册圆石斧头
    public static final Item COBBLESTONE_AXE_HEAD = ModTools.registerItem("cobblestone_axe_head",new Item.Properties());
//  注册燧石斧头
    public static final Item FLINT_AXE_HEAD = ModTools.registerItem("flint_axe_head",new Item.Properties());
//  注册铜质斧头
    public static final Item COPPER_AXE_HEAD = ModTools.registerItem("copper_axe_head",new Item.Properties());
//  注册铁质斧头
    public static final Item IRON_AXE_HEAD = ModTools.registerItem("iron_axe_head",new Item.Properties());
//  注册金质斧头
    public static final Item GOLDEN_AXE_HEAD = ModTools.registerItem("golden_axe_head",new Item.Properties());
//  注册钻石斧头
    public static final Item DIAMOND_AXE_HEAD = ModTools.registerItem("diamond_axe_head",new Item.Properties());
//  注册紫水晶斧头
    public static final Item AMETHYST_AXE_HEAD = ModTools.registerItem("amethyst_axe_head",new Item.Properties());
//  注册海绵斧头
    public static final Item SPONGE_AXE_HEAD = ModTools.registerItem("sponge_axe_head",new Item.Properties());
//  注册凋零斧头
    public static final Item WITHERBONE_AXE_HEAD = ModTools.registerItem("witherbone_axe_head",new Item.Properties());
//  注册煤炭斧头
    public static final Item COAL_AXE_HEAD = ModTools.registerItem("coal_axe_head",new Item.Properties());
//  注册仙人掌斧头
    public static final Item CACTUS_AXE_HEAD = ModTools.registerItem("cactus_axe_head",new Item.Properties());
//  注册木质锄头
    public static final Item WOODEN_HOE_HEAD = ModTools.registerItem("wooden_hoe_head",new Item.Properties());
//  注册骨质锄头
    public static final Item BONE_HOE_HEAD = ModTools.registerItem("bone_hoe_head",new Item.Properties());
//  注册圆石锄头
    public static final Item COBBLESTONE_HOE_HEAD = ModTools.registerItem("cobblestone_hoe_head",new Item.Properties());
//  注册燧石锄头
    public static final Item FLINT_HOE_HEAD = ModTools.registerItem("flint_hoe_head",new Item.Properties());
//  注册铜质锄头
    public static final Item COPPER_HOE_HEAD = ModTools.registerItem("copper_hoe_head",new Item.Properties());
//  注册铁质锄头
    public static final Item IRON_HOE_HEAD = ModTools.registerItem("iron_hoe_head",new Item.Properties());
//  注册金质锄头
    public static final Item GOLDEN_HOE_HEAD = ModTools.registerItem("golden_hoe_head",new Item.Properties());
//  注册钻石锄头
    public static final Item DIAMOND_HOE_HEAD = ModTools.registerItem("diamond_hoe_head",new Item.Properties());
//  注册紫水晶锄头
    public static final Item AMETHYST_HOE_HEAD = ModTools.registerItem("amethyst_hoe_head",new Item.Properties());
//  注册海绵锄头
    public static final Item SPONGE_HOE_HEAD = ModTools.registerItem("sponge_hoe_head",new Item.Properties());
//  注册凋零锄头
    public static final Item WITHERBONE_HOE_HEAD = ModTools.registerItem("witherbone_hoe_head",new Item.Properties());
//  注册煤炭锄头
    public static final Item COAL_HOE_HEAD = ModTools.registerItem("coal_hoe_head",new Item.Properties());
//  注册仙人掌锄头
    public static final Item CACTUS_HOE_HEAD = ModTools.registerItem("cactus_hoe_head",new Item.Properties());
//  注册木质剑刃
    public static final Item WOODEN_SWORD_BLADE = ModTools.registerItem("wooden_sword_blade",new Item.Properties());
//  注册骨质剑刃
    public static final Item BONE_SWORD_BLADE = ModTools.registerItem("bone_sword_blade",new Item.Properties());
//  注册圆石剑刃
    public static final Item COBBLESTONE_SWORD_BLADE = ModTools.registerItem("cobblestone_sword_blade",new Item.Properties());
//  注册燧石剑刃
    public static final Item FLINT_SWORD_BLADE = ModTools.registerItem("flint_sword_blade",new Item.Properties());
//  注册铜质剑刃
    public static final Item COPPER_SWORD_BLADE = ModTools.registerItem("copper_sword_blade",new Item.Properties());
//  注册铁质剑刃
    public static final Item IRON_SWORD_BLADE = ModTools.registerItem("iron_sword_blade",new Item.Properties());
//  注册金质剑刃
    public static final Item GOLDEN_SWORD_BLADE = ModTools.registerItem("golden_sword_blade",new Item.Properties());
//  注册钻石剑刃
    public static final Item DIAMOND_SWORD_BLADE = ModTools.registerItem("diamond_sword_blade",new Item.Properties());
//  注册紫水晶剑刃
    public static final Item AMETHYST_SWORD_BLADE = ModTools.registerItem("amethyst_sword_blade",new Item.Properties());
//  注册海绵剑刃
    public static final Item SPONGE_SWORD_BLADE = ModTools.registerItem("sponge_sword_blade",new Item.Properties());
//  注册凋零剑刃
    public static final Item WITHERBONE_SWORD_BLADE = ModTools.registerItem("witherbone_sword_blade",new Item.Properties());
//  注册煤炭剑刃
    public static final Item COAL_SWORD_BLADE = ModTools.registerItem("coal_sword_blade",new Item.Properties());
//  注册仙人掌剑刃
    public static final Item CACTUS_SWORD_BLADE = ModTools.registerItem("cactus_sword_blade",new Item.Properties());


    public static void initialize() {
        org.yiqiu.modular.ToolDefinitions.initialize();
        ModularToolRegistry.initialize();
    }
}