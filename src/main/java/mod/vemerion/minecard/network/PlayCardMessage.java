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

public class PlayCardMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<PlayCardMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "playcardmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, PlayCardMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), PlayCardMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private int cardId;
	private int leftId;

	public PlayCardMessage(BlockPos pos, int cardId, int leftId) {
		super(pos);
		this.cardId = cardId;
		this.leftId = leftId;
	}

	@Override
	protected void encodeAdditional(FriendlyByteBuf buffer) {
		buffer.writeInt(cardId);
		buffer.writeInt(leftId);
	}

	public static PlayCardMessage decode(final FriendlyByteBuf buffer) {
		return new PlayCardMessage(buffer.readBlockPos(), buffer.readInt(), buffer.readInt());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.playCard(cardId, leftId);
	}
}
