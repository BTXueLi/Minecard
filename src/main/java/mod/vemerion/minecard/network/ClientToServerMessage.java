package mod.vemerion.minecard.network;

import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public abstract class ClientToServerMessage implements CustomPacketPayload {

	private BlockPos pos;

	public ClientToServerMessage(BlockPos pos) {
		this.pos = pos;
	}

	public final void encode(final FriendlyByteBuf buffer) {
		buffer.writeBlockPos(pos);
		encodeAdditional(buffer);
	}

	protected void encodeAdditional(final FriendlyByteBuf buffer) {

	}

	protected abstract void handle(GameBlockEntity game, ServerPlayer sender);

	protected boolean canAlwaysBeReceived() {
		return false;
	}

	public final void handle(final IPayloadContext context) {
		context.enqueueWork(() -> {
			var sender = (ServerPlayer) context.player();
			var level = sender.level();
			if (level.isLoaded(pos) && level.getBlockEntity(pos) instanceof GameBlockEntity game
					&& game.canReceiveMessage(sender) && (game.isPlayerTurn(sender) || canAlwaysBeReceived())) {
				handle(game, sender);
			}
		});
	}
}
