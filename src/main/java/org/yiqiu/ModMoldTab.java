package org.yiqiu;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.yiqiu.item.Moditem;

public class ModMoldTab {

    public static final ResourceKey<CreativeModeTab> MOLD_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(Crafting_Master.MOD_ID, "mold_tab")
    );

    public static final CreativeModeTab MOLD_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(Moditem.MOLD_CORE))
            .title(Component.translatable("itemGroup.crafting_master.mold_tab"))
            .displayItems((params, output) -> {
                output.accept(Moditem.MOLD_CORE);
                output.accept(Moditem.SWORD_BLADE_MOLD);
                output.accept(Moditem.WIDE_GUARD_MOLD);
                output.accept(Moditem.TOOL_HANDLE_MOLD);
                output.accept(Moditem.AXE_HANDLE_MOLD);
                output.accept(Moditem.BINDING_MOLD);
                output.accept(Moditem.PICKAXE_HEAD_MOLD);
                output.accept(Moditem.SHOVEL_HEAD_MOLD);
                output.accept(Moditem.HOE_HEAD_MOLD);
                output.accept(Moditem.ARMOR_MOLD);
                output.accept(Moditem.LEGGINGS_MOLD);
                output.accept(Moditem.HELMET_MOLD);
                output.accept(Moditem.BOOTS_MOLD);
                output.accept(Moditem.BLANK_MOLD);
                output.accept(Moditem.WOODEN_HANDLE);
                output.accept(Moditem.BONE_HANDLE);
                output.accept(Moditem.GOLDEN_HANDLE);
                output.accept(Moditem.DIAMOND_HANDLE);
                output.accept(Moditem.COBBLESTONE_HANDLE);
                output.accept(Moditem.FLINT_HANDLE);
                output.accept(Moditem.COPPER_HANDLE);
                output.accept(Moditem.IRON_HANDLE);
                output.accept(Moditem.CACUTS_HANDLE);
                output.accept(Moditem.SPONGE_HANDLE);
                output.accept(Moditem.AMETHYST_HANDLE);
                output.accept(Moditem.WITHERBONE_HANDLE);
                output.accept(Moditem.COAL_HANDLE);
                output.accept(Moditem.WOODEN_BINDING);
                output.accept(Moditem.BONE_BINDING);
                output.accept(Moditem.COBBLESTONE_BINDING);
                output.accept(Moditem.FLINT_BINDING);
                output.accept(Moditem.COPPER_BINDING);
                output.accept(Moditem.IRON_BINDING);
                output.accept(Moditem.GOLDEN_BINDING);
                output.accept(Moditem.DIAMOND_BINDING);
                output.accept(Moditem.SPONGE_BINDING);
                output.accept(Moditem.AMETHYST_BINDING);
                output.accept(Moditem.WITHERBONE_BINDING);
                output.accept(Moditem.COAL_BINDING);
                output.accept(Moditem.CACTUS_BINDING);
                output.accept(Moditem.BONE_PICKAXE_HEAD);
                output.accept(Moditem.COBBLESTONE_PICKAXE_HEAD);
                output.accept(Moditem.FLINT_PICKAXE_HEAD);
                output.accept(Moditem.COPPER_PICKAXE_HEAD);
                output.accept(Moditem.IRON_PICKAXE_HEAD);
                output.accept(Moditem.GOLDEN_PICKAXE_HEAD);
                output.accept(Moditem.DIAMOND_PICKAXE_HEAD);
                output.accept(Moditem.AMETHYST_PICKAXE_HEAD);
                output.accept(Moditem.SPONGE_PICKAXE_HEAD);
                output.accept(Moditem.WITHERBONE_PICKAXE_HEAD);
                output.accept(Moditem.COAL_PICKAXE_HEAD);
                output.accept(Moditem.CACTUS_PICKAXE_HEAD);
                output.accept(Moditem.WOODEN_PICKAXE_HEAD);
                output.accept(Moditem.WOODEN_SHOVEL_HEAD);
                output.accept(Moditem.BONE_SHOVEL_HEAD);
                output.accept(Moditem.COBBLESTONE_SHOVEL_HEAD);
                output.accept(Moditem.FLINT_SHOVEL_HEAD);
                output.accept(Moditem.COPPER_SHOVEL_HEAD);
                output.accept(Moditem.IRON_SHOVEL_HEAD);
                output.accept(Moditem.GOLDEN_SHOVEL_HEAD);
                output.accept(Moditem.DIAMOND_SHOVEL_HEAD);
                output.accept(Moditem.AMETHYST_SHOVEL_HEAD);
                output.accept(Moditem.SPONGE_SHOVEL_HEAD);
                output.accept(Moditem.WITHERBONE_SHOVEL_HEAD);
                output.accept(Moditem.COAL_SHOVEL_HEAD);
                output.accept(Moditem.CACTUS_SHOVEL_HEAD);
                output.accept(Moditem.WOODEN_AXE_HEAD);
                output.accept(Moditem.BONE_AXE_HEAD);
                output.accept(Moditem.COBBLESTONE_AXE_HEAD);
                output.accept(Moditem.FLINT_AXE_HEAD);
                output.accept(Moditem.COPPER_AXE_HEAD);
                output.accept(Moditem.IRON_AXE_HEAD);
                output.accept(Moditem.GOLDEN_AXE_HEAD);
                output.accept(Moditem.DIAMOND_AXE_HEAD);
                output.accept(Moditem.AMETHYST_AXE_HEAD);
                output.accept(Moditem.SPONGE_AXE_HEAD);
                output.accept(Moditem.WITHERBONE_AXE_HEAD);
                output.accept(Moditem.COAL_AXE_HEAD);
                output.accept(Moditem.CACTUS_AXE_HEAD);
                output.accept(Moditem.WOODEN_HOE_HEAD);
                output.accept(Moditem.BONE_HOE_HEAD);
                output.accept(Moditem.COBBLESTONE_HOE_HEAD);
                output.accept(Moditem.FLINT_HOE_HEAD);
                output.accept(Moditem.COPPER_HOE_HEAD);
                output.accept(Moditem.IRON_HOE_HEAD);
                output.accept(Moditem.GOLDEN_HOE_HEAD);
                output.accept(Moditem.DIAMOND_HOE_HEAD);
                output.accept(Moditem.AMETHYST_HOE_HEAD);
                output.accept(Moditem.SPONGE_HOE_HEAD);
                output.accept(Moditem.WITHERBONE_HOE_HEAD);
                output.accept(Moditem.COAL_HOE_HEAD);
                output.accept(Moditem.CACTUS_HOE_HEAD);
                output.accept(Moditem.WOODEN_SWORD_BLADE);
                output.accept(Moditem.BONE_SWORD_BLADE);
                output.accept(Moditem.COBBLESTONE_SWORD_BLADE);
                output.accept(Moditem.FLINT_SWORD_BLADE);
                output.accept(Moditem.COPPER_SWORD_BLADE);
                output.accept(Moditem.IRON_SWORD_BLADE);
                output.accept(Moditem.GOLDEN_SWORD_BLADE);
                output.accept(Moditem.DIAMOND_SWORD_BLADE);
                output.accept(Moditem.AMETHYST_SWORD_BLADE);
                output.accept(Moditem.SPONGE_SWORD_BLADE);
                output.accept(Moditem.WITHERBONE_SWORD_BLADE);
                output.accept(Moditem.COAL_SWORD_BLADE);
                output.accept(Moditem.CACTUS_SWORD_BLADE);
                // 添加所有模组宽护手
                output.accept(Moditem.WOODEN_CROSSGUARD);
                output.accept(Moditem.BONE_CROSSGUARD);
                output.accept(Moditem.COBBLESTONE_CROSSGUARD);
                output.accept(Moditem.FLINT_CROSSGUARD);
                output.accept(Moditem.COPPER_CROSSGUARD);
                output.accept(Moditem.IRON_CROSSGUARD);
                output.accept(Moditem.GOLDEN_CROSSGUARD);
                output.accept(Moditem.DIAMOND_CROSSGUARD);
                output.accept(Moditem.AMETHYST_CROSSGUARD);
                output.accept(Moditem.SPONGE_CROSSGUARD);
                output.accept(Moditem.WITHERBONE_CROSSGUARD);
                output.accept(Moditem.COAL_CROSSGUARD);
                output.accept(Moditem.CACTUS_CROSSGUARD);

            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, MOLD_TAB_KEY, MOLD_TAB);
    }
}