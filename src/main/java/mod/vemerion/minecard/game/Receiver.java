package mod.vemerion.minecard.game;

import java.util.UUID;

import mod.vemerion.minecard.network.Network;
import mod.vemerion.minecard.network.ServerToClientMessage;
import net.minecraft.server.level.ServerPlayer;

public abstract class Receiver {

	public abstract UUID getId();

	public abstract void receiver(ServerToClientMessage message);

	public static class AI extends Receiver {
		private AIPlayer ai;

		public AI(AIPlayer ai) {
			this.ai = ai;
		}

		@Override
		public UUID getId() {
			return ai.getId();
		}

		@Override
		public void receiver(ServerToClientMessage message) {
			message.handle(ai);
		}
	}

	public static class Player extends Receiver {
		private ServerPlayer player;

		public Player(ServerPlayer player) {
			this.player = player;
		}

		@Override
		public UUID getId() {
			return player.getUUID();
		}

		@Override
		public void receiver(ServerToClientMessage message) {
			Network.sendToPlayer(player, message);
		}
	}
}
