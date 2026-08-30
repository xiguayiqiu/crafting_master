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

public class ModCreativeTabs {

    public static final ResourceKey<CreativeModeTab> CRAFTING_MASTER_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(Crafting_Master.MOD_ID, "crafting_master_tab")
    );

    public static final CreativeModeTab CRAFTING_MASTER_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(Moditem.SKULL_CORE))
            .title(Component.translatable("itemGroup.crafting_master.crafting_master_tab"))
            .displayItems((params, output) -> {
                output.accept(Moditem.SKULL_CORE);
                output.accept(Moditem.WITHERBONE);
            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CRAFTING_MASTER_TAB_KEY, CRAFTING_MASTER_TAB);
    }
}
