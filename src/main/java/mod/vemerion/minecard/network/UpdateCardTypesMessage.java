package mod.vemerion.minecard.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.HashMap;
import java.util.Map;

import mod.vemerion.minecard.game.CardType;
import mod.vemerion.minecard.game.Cards;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class UpdateCardTypesMessage implements CustomPacketPayload {

	public static final CustomPacketPayload.Type<UpdateCardTypesMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "updatecardtypesmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UpdateCardTypesMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), UpdateCardTypesMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private Map<ResourceLocation, CardType> cardTypes;

	public UpdateCardTypesMessage(Map<ResourceLocation, CardType> cardTypes) {
		this.cardTypes = cardTypes;
	}

	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeInt(cardTypes.size());
		for (var entry : cardTypes.entrySet()) {
			buffer.writeResourceLocation(entry.getKey());
			MessageUtil.encode(buffer, entry.getValue(), CardType.CODEC);
		}
	}

	public static UpdateCardTypesMessage decode(final FriendlyByteBuf buffer) {
		Map<ResourceLocation, CardType> cardTypes = new HashMap<>();
		int size = buffer.readInt();
		for (int i = 0; i < size; i++) {
			var key = buffer.readResourceLocation();
			cardTypes.put(key, MessageUtil.decode(buffer, CardType.CODEC));
		}
		return new UpdateCardTypesMessage(cardTypes);
	}

	public void handle(final IPayloadContext context) {
		context.enqueueWork(() -> Cards.getInstance(true).addCardTypes(cardTypes));
	}
}
