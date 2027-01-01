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

public class PlayerChoiceResponseMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<PlayerChoiceResponseMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "playerchoiceresponsemessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, PlayerChoiceResponseMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), PlayerChoiceResponseMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private int selected;

	public PlayerChoiceResponseMessage(BlockPos pos, int selected) {
		super(pos);
		this.selected = selected;
	}

	@Override
	protected void encodeAdditional(FriendlyByteBuf buffer) {
		buffer.writeInt(selected);
	}

	public static PlayerChoiceResponseMessage decode(final FriendlyByteBuf buffer) {
		return new PlayerChoiceResponseMessage(buffer.readBlockPos(), buffer.readInt());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.choice(selected);
	}
}
