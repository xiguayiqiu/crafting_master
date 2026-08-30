package org.yiqiu.client;

import net.fabricmc.api.ClientModInitializer;

public class Crafting_MasterClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// 注册技能键位（左 Ctrl）
		ModKeymapClient.register();
	}
}