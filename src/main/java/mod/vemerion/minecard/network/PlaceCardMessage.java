package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.UUID;

import mod.vemerion.minecard.game.Card;
import net.minecraft.network.FriendlyByteBuf;

public class PlaceCardMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<PlaceCardMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "placecardmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, PlaceCardMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), PlaceCardMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID id;
	private Card card;
	private int leftId;

	public PlaceCardMessage(UUID id, Card card, int leftId) {
		this.id = id;
		this.card = card;
		this.leftId = leftId;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(id);
		MessageUtil.encodeCard(buffer, card);
		buffer.writeInt(leftId);
	}

	public static PlaceCardMessage decode(final FriendlyByteBuf buffer) {
		return new PlaceCardMessage(buffer.readUUID(), MessageUtil.decodeCard(buffer), buffer.readInt());
	}

	@Override
	public void handle(GameClient client) {
		client.placeCard(id, card, leftId);
	}
}
