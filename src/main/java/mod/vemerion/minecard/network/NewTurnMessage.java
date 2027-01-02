package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;

public class NewTurnMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<NewTurnMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "newturnmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, NewTurnMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), NewTurnMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID current;

	public NewTurnMessage(UUID current) {
		this.current = current;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(current);
	}

	public static NewTurnMessage decode(final FriendlyByteBuf buffer) {
		return new NewTurnMessage(buffer.readUUID());
	}

	@Override
	public void handle(GameClient client) {
		client.setCurrent(current);
	}
}
