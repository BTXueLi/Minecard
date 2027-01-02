package mod.vemerion.minecard.game;

import java.util.UUID;

import io.netty.buffer.Unpooled;
import mod.vemerion.minecard.network.Network;
import mod.vemerion.minecard.network.ServerToClientMessage;
import net.minecraft.network.FriendlyByteBuf;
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
			// The AI must not share card lists/objects with the server game state
			var buffer = new FriendlyByteBuf(Unpooled.buffer());
			try {
				message.encode(buffer);
				message.create(buffer).handle(ai);
			} finally {
				buffer.release();
			}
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
			// Netty serializes packets asynchronously; encode on the calling thread
			// into a detached copy so later card mutations cannot race with encoding.
			var buffer = new FriendlyByteBuf(Unpooled.buffer());
			try {
				message.encode(buffer);
				Network.sendToPlayer(player, message.create(buffer));
			} finally {
				buffer.release();
			}
		}
	}
}
