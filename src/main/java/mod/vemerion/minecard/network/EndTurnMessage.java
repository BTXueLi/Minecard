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

public class EndTurnMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<EndTurnMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "endturnmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, EndTurnMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), EndTurnMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public EndTurnMessage(BlockPos pos) {
		super(pos);
	}

	public static EndTurnMessage decode(final FriendlyByteBuf buffer) {
		return new EndTurnMessage(buffer.readBlockPos());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.endTurn();
	}

}
