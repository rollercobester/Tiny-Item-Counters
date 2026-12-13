package qoby.tiny_item_counters;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(TinyItemCounters.MOD_ID)
public class TinyItemCounters {
	public static final String MOD_ID = "tiny-item-counters";

	public TinyItemCounters() {
		if (FMLEnvironment.dist == Dist.CLIENT) {
			TinyItemCountersClient.init();
		}
	}
}
