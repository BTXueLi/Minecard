package mod.vemerion.minecard.network;

import mod.vemerion.minecard.screen.GameScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

/** Keeps client-only screen references out of the common network payload classes. */
@OnlyIn(Dist.CLIENT)
public final class ClientGameOpener {
	private ClientGameOpener() {}

	public static void openGame(OpenGameMessage message) {
		var mc = Minecraft.getInstance();
		if (mc != null) {
			mc.setScreen(new GameScreen(message.state, message.tutorialStep, message.history, message.stats,
					message.names, message.pos));
		}
	}
}
