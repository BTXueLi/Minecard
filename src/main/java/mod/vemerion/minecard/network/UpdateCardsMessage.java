package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.List;

import mod.vemerion.minecard.game.Card;
import net.minecraft.network.FriendlyByteBuf;

public class UpdateCardsMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<UpdateCardsMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "updatecardsmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UpdateCardsMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), UpdateCardsMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private List<Card> cards;

	public UpdateCardsMessage(List<Card> cards) {
		this.cards = cards;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeCollection(cards, MessageUtil::encodeCard);
	}

	public static UpdateCardsMessage decode(final FriendlyByteBuf buffer) {
		return new UpdateCardsMessage(buffer.readList(MessageUtil::decodeCard));
	}

	@Override
	public void handle(GameClient client) {
		for (var card : cards)
			client.updateCard(card);
	}
}
