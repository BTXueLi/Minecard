package mod.vemerion.minecard.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.Map;
import java.util.UUID;

import mod.vemerion.minecard.game.CardProperty;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class SetPropertiesMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<SetPropertiesMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "setpropertiesmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SetPropertiesMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), SetPropertiesMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID id;
	private int cardId;
	private Map<ResourceLocation, Integer> properties;

	public SetPropertiesMessage(UUID id, int cardId, Map<ResourceLocation, Integer> properties) {
		this.id = id;
		this.cardId = cardId;
		this.properties = properties;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(id);
		buffer.writeInt(cardId);
		MessageUtil.encode(buffer, properties, CardProperty.CODEC_MAP);
	}

	public static SetPropertiesMessage decode(final FriendlyByteBuf buffer) {
		return new SetPropertiesMessage(buffer.readUUID(), buffer.readInt(),
				MessageUtil.decode(buffer, CardProperty.CODEC_MAP));
	}

	@Override
	public void handle(GameClient client) {
		client.setProperties(id, cardId, properties);
	}
}
