package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.List;
import java.util.UUID;

import mod.vemerion.minecard.game.Card;
import net.minecraft.network.FriendlyByteBuf;

public class DrawCardsMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<DrawCardsMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "drawcardsmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, DrawCardsMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), DrawCardsMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID id;
	private List<Card> cards;
	private boolean shrinkDeck;

	public DrawCardsMessage(UUID id, List<Card> cards, boolean shrinkDeck) {
		this.id = id;
		this.cards = cards;
		this.shrinkDeck = shrinkDeck;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(id);
		buffer.writeCollection(cards, MessageUtil::encodeCard);
		buffer.writeBoolean(shrinkDeck);
	}

	public static DrawCardsMessage decode(final FriendlyByteBuf buffer) {
		return new DrawCardsMessage(buffer.readUUID(), buffer.readList(MessageUtil::decodeCard), buffer.readBoolean());
	}

	@Override
	public void handle(GameClient client) {
		client.drawCards(id, cards, shrinkDeck);
	}
}
