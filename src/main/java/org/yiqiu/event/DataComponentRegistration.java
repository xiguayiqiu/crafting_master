package org.yiqiu.event;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.yiqiu.item.ModDataComponents;

public class DataComponentRegistration {
    public static void register() {
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceKey.create(Registries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath("crafting_master", "experience_data")), ModDataComponents.EXPERIENCE_DATA);
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceKey.create(Registries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath("crafting_master", "upgrade_uuid")), ModDataComponents.UPGRADE_UUID);
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceKey.create(Registries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath("crafting_master", "part_material")), ModDataComponents.PART_MATERIAL);
        Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ResourceKey.create(Registries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath("crafting_master", "tool_materials")), ModDataComponents.TOOL_MATERIALS);
    }
}