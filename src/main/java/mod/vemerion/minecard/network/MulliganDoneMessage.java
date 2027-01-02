package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;

public class MulliganDoneMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<MulliganDoneMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "mulligandonemessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, MulliganDoneMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), MulliganDoneMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID id;

	public MulliganDoneMessage(UUID id) {
		this.id = id;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(id);
	}

	public static MulliganDoneMessage decode(final FriendlyByteBuf buffer) {
		return new MulliganDoneMessage(buffer.readUUID());
	}

	@Override
	public void handle(GameClient client) {
		client.mulliganDone(id);
	}
}
