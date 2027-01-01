package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class CloseGameMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<CloseGameMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "closegamemessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, CloseGameMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), CloseGameMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public CloseGameMessage(BlockPos pos) {
		super(pos);
	}

	public static CloseGameMessage decode(final FriendlyByteBuf buffer) {
		return new CloseGameMessage(buffer.readBlockPos());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.closeGame(sender);
	}

	@Override
	protected boolean canAlwaysBeReceived() {
		return true;
	}

}
