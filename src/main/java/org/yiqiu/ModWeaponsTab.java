package org.yiqiu;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.yiqiu.item.ModAxes;
import org.yiqiu.item.ModSwords;

public class ModWeaponsTab {

    public static final ResourceKey<CreativeModeTab> WEAPONS_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath("crafting_master", "weapons_tab")
    );

    public static final CreativeModeTab WEAPONS_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModSwords.EMERALD_SWORD))
            .title(Component.translatable("itemGroup.crafting_master.weapons_tab"))
            .displayItems((params, output) -> {
                output.accept(ModSwords.EMERALD_SWORD);
                output.accept(ModSwords.EMERALD_SWORD_BLAZE);
                output.accept(ModSwords.EMERALD_SWORD_CRUSHED_BONE);
                output.accept(ModAxes.EMERALD_AXE);

            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, WEAPONS_TAB_KEY, WEAPONS_TAB);
    }
}