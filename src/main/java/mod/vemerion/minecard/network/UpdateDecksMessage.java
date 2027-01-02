package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.Map;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;

public class UpdateDecksMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<UpdateDecksMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "updatedecksmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, UpdateDecksMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), UpdateDecksMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private Map<UUID, Integer> sizes;

	public UpdateDecksMessage(Map<UUID, Integer> sizes) {
		this.sizes = sizes;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeMap(sizes, (b, k) -> b.writeUUID(k), (b, v) -> b.writeInt(v));
	}

	public static UpdateDecksMessage decode(final FriendlyByteBuf buffer) {
		return new UpdateDecksMessage(buffer.readMap(b -> b.readUUID(), b -> b.readInt()));
	}

	@Override
	public void handle(GameClient client) {
		client.updateDecks(sizes);
	}
}
