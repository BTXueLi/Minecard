package mod.vemerion.minecard.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.HashMap;
import java.util.Map;

import mod.vemerion.minecard.game.CardProperties;
import mod.vemerion.minecard.game.CardProperty;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class UpdateCardPropertiesMessage implements CustomPacketPayload {

	public static final CustomPacketPayload.Type<UpdateCardPropertiesMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "updatecardpropertiesmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UpdateCardPropertiesMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), UpdateCardPropertiesMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private Map<ResourceLocation, CardProperty> cardProperties;

	public UpdateCardPropertiesMessage(Map<ResourceLocation, CardProperty> cardProperties) {
		this.cardProperties = cardProperties;
	}

	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeInt(cardProperties.size());
		for (var entry : cardProperties.entrySet()) {
			buffer.writeResourceLocation(entry.getKey());
			MessageUtil.encode(buffer, entry.getValue(), CardProperty.CODEC);
		}
	}

	public static UpdateCardPropertiesMessage decode(final FriendlyByteBuf buffer) {
		Map<ResourceLocation, CardProperty> cardProperties = new HashMap<>();
		int size = buffer.readInt();
		for (int i = 0; i < size; i++) {
			var key = buffer.readResourceLocation();
			cardProperties.put(key, MessageUtil.decode(buffer, CardProperty.CODEC));
		}
		return new UpdateCardPropertiesMessage(cardProperties);
	}

	public void handle(final IPayloadContext context) {
		context.enqueueWork(() -> CardProperties.getInstance(true).addProperties(cardProperties));
	}
}
