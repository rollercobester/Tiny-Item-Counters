package qoby.tiny_item_counters;

import net.minecraftforge.common.MinecraftForge;

public final class TinyItemCountersClient {
	private TinyItemCountersClient() {
	}

	public static void init() {
		TinyItemCountersConfig.load();
		MinecraftForge.registerConfigScreen(ConfigScreen::new);
	}
}
