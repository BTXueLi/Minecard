package mod.vemerion.minecard;

import mod.vemerion.minecard.init.ModAnimationConfigs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Client-only entrypoint: animation config types reference client classes. */
@Mod(value = Main.MODID, dist = Dist.CLIENT)
public class MinecardClient {
	public MinecardClient(IEventBus bus) {
		ModAnimationConfigs.ANIMATION_CONFIGS.register(bus);
	}
}
