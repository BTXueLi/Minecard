package mod.vemerion.minecard.eventsubscriber;

import java.util.List;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.capability.CardData;
import mod.vemerion.minecard.game.CardProperties;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.init.ModAdvancements;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = Main.MODID, bus = Bus.GAME)
public class ForgeEventSubscriber {

	@SubscribeEvent
	public static void addReloadListeners(AddReloadListenerEvent event) {
		event.addListener(Cards.getInstance(false));
		event.addListener(CardProperties.getInstance(false));
	}

	@SubscribeEvent
	public static void synchDataDriven(PlayerLoggedInEvent event) {
		Cards.getInstance(false).sendAllCardTypeMessage((ServerPlayer) event.getEntity());
		CardProperties.getInstance(false).sendAllCardPropertiesMessage((ServerPlayer) event.getEntity());
	}

	@SubscribeEvent
	public static void collectCard(PlayerTickEvent.Post event) {
		if (event.getEntity() instanceof ServerPlayer player) {
			var inv = player.getInventory();
			for (var l : List.of(inv.items, inv.offhand)) {
				for (var stack : l) {
					CardData.getType(stack).ifPresent(rl -> {
						ModAdvancements.COLLECT_CARD.get().trigger(player, rl);
					});
				}
			}
		}
	}
}
