package qoby.tiny_item_counters;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// Forge and NeoForge mod IDs cannot contain '-', so the ID differs from the Fabric jar.
// Assets keep the tiny-item-counters folder; nothing here looks them up by mod ID.
@Mod(value = TinyItemCounters.MOD_ID, dist = Dist.CLIENT)
public class TinyItemCounters {
	public static final String MOD_ID = "tiny_item_counters";

	public TinyItemCounters(ModContainer container) {
		TinyItemCountersConfig.load();
		// Pass the instance, not a lambda: a lambda matches both the (Class, T) and the
		// (Class, Supplier) overloads, which javac rejects as ambiguous.
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigScreenFactory.create());
	}
}
