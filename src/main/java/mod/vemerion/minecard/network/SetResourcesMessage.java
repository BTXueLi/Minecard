package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;

public class SetResourcesMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<SetResourcesMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "setresourcesmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SetResourcesMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), SetResourcesMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID id;
	private int resources;
	private int maxResources;

	public SetResourcesMessage(UUID id, int resources, int maxResources) {
		this.id = id;
		this.resources = resources;
		this.maxResources = maxResources;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(id);
		buffer.writeInt(resources);
		buffer.writeInt(maxResources);
	}

	public static SetResourcesMessage decode(final FriendlyByteBuf buffer) {
		return new SetResourcesMessage(buffer.readUUID(), buffer.readInt(), buffer.readInt());
	}

	@Override
	public void handle(GameClient client) {
		client.setResources(id, resources, maxResources);
	}
}
