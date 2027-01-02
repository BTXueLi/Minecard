package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import net.minecraft.network.FriendlyByteBuf;

public class GameOverMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<GameOverMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "gameovermessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, GameOverMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), GameOverMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
	}

	public static GameOverMessage decode(final FriendlyByteBuf buffer) {
		return new GameOverMessage();
	}

	@Override
	public void handle(GameClient client) {
		client.gameOver();
	}
}
