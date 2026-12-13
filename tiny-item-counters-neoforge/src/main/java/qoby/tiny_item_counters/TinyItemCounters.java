package qoby.tiny_item_counters;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// NeoForge mod IDs cannot contain '-', so the ID differs from the Fabric and Forge jars.
// Assets keep the tiny-item-counters folder; nothing here looks them up by mod ID.
@Mod(value = TinyItemCounters.MOD_ID, dist = Dist.CLIENT)
public class TinyItemCounters {
	public static final String MOD_ID = "tiny_item_counters";

	public TinyItemCounters(ModContainer container) {
		TinyItemCountersConfig.load();
		IConfigScreenFactory factory = ConfigScreenFactory.create();
		container.registerExtensionPoint(IConfigScreenFactory.class, () -> factory);
	}
}
