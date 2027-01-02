package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.HistoryEntry;
import net.minecraft.network.FriendlyByteBuf;

public class HistoryMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<HistoryMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "historymessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, HistoryMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), HistoryMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private HistoryEntry entry;

	public HistoryMessage(HistoryEntry entry) {
		this.entry = entry;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		MessageUtil.encode(buffer, entry, HistoryEntry.CODEC);
	}

	public static HistoryMessage decode(final FriendlyByteBuf buffer) {
		return new HistoryMessage(MessageUtil.decode(buffer, HistoryEntry.CODEC));
	}

	@Override
	public void handle(GameClient client) {
		client.history(entry);
	}
}
