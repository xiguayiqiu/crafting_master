package org.yiqiu;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.yiqiu.event.DataComponentRegistration;
import org.yiqiu.item.ModAxes;
import org.yiqiu.item.ModHoes;
import org.yiqiu.item.Moditem;
import org.yiqiu.item.ModPickaxes;
import org.yiqiu.item.ModSwords;
import org.yiqiu.ModWeaponsTab;
import org.yiqiu.item.ModShovels;

public class Crafting_Master implements ModInitializer {
	public static final String MOD_ID = "crafting_master";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DataComponentRegistration.register();
		Moditem.initialize();
		org.yiqiu.modular.MaterialRegistry.init();
		org.yiqiu.modular.ToolDefinitions.initialize();
		ModSwords.initialize();
		ModAxes.initialize();
		ModPickaxes.initialize();
		ModHoes.initialize();
		ModShovels.initialize();
		ModCreativeTabs.initialize();
		ModWeaponsTab.initialize();
		ModMoldTab.initialize();
		org.yiqiu.event.ExperienceEvents.register();
		org.yiqiu.event.UnbreakingHandler.register();
		org.yiqiu.event.ModKeymap.register();
		org.yiqiu.event.EmeraldSwordOrbitManager.register();
		org.yiqiu.item.ModDataComponents.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}