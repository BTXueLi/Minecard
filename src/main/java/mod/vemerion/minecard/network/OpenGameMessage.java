package mod.vemerion.minecard.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import mod.vemerion.minecard.capability.PlayerStats;
import mod.vemerion.minecard.game.Card;
import mod.vemerion.minecard.game.HistoryEntry;
import mod.vemerion.minecard.game.MessagePlayerState;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;

public class OpenGameMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<OpenGameMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "opengamemessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, OpenGameMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), OpenGameMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	List<MessagePlayerState> state;
	int tutorialStep;
	List<HistoryEntry> history;
	PlayerStats stats;
	Map<UUID, String> names;
	BlockPos pos;

	public OpenGameMessage(List<MessagePlayerState> state, int tutorialStep, List<HistoryEntry> history,
			PlayerStats stats, Map<UUID, String> names, BlockPos pos) {
		this.state = state;
		this.tutorialStep = tutorialStep;
		this.history = history;
		this.stats = stats;
		this.names = names;
		this.pos = pos;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		for (var player : state)
			writePlayer(buffer, player);
		buffer.writeInt(tutorialStep);
		buffer.writeCollection(history, (b, e) -> MessageUtil.encode(b, e, HistoryEntry.CODEC));
		MessageUtil.encode(buffer, stats, PlayerStats.CODEC);
		buffer.writeMap(names, (b, key) -> b.writeUUID(key), (b, value) -> b.writeUtf(value));
		buffer.writeBlockPos(pos);
	}

	private static void writePlayer(final FriendlyByteBuf buffer, MessagePlayerState player) {
		buffer.writeUUID(player.id);
		buffer.writeInt(player.deck);
		writeCards(buffer, player.hand);
		writeCards(buffer, player.board);
		buffer.writeInt(player.resources);
		buffer.writeInt(player.maxResources);
		buffer.writeBoolean(player.mulligan);
	}

	private static MessagePlayerState readPlayer(final FriendlyByteBuf buffer) {
		return new MessagePlayerState(buffer.readUUID(), buffer.readInt(), readCards(buffer), readCards(buffer),
				buffer.readInt(), buffer.readInt(), buffer.readBoolean());
	}

	private static void writeCards(final FriendlyByteBuf buffer, List<Card> cards) {
		buffer.writeInt(cards.size());
		for (var card : cards) {
			MessageUtil.encodeCard(buffer, card);
		}
	}

	private static List<Card> readCards(final FriendlyByteBuf buffer) {
		List<Card> result = new ArrayList<>();
		int size = buffer.readInt();
		for (int i = 0; i < size; i++) {
			result.add(MessageUtil.decodeCard(buffer));
		}
		return result;
	}

	public static OpenGameMessage decode(final FriendlyByteBuf buffer) {
		return new OpenGameMessage(List.of(readPlayer(buffer), readPlayer(buffer)), buffer.readInt(),
				buffer.readList(b -> MessageUtil.decode(b, HistoryEntry.CODEC)),
				MessageUtil.decode(buffer, PlayerStats.CODEC), buffer.readMap(b -> b.readUUID(), b -> b.readUtf()),
				buffer.readBlockPos());
	}

	@Override
	public void handle(GameClient client) {
		client.openGame(state, pos);
	}

	@Override
	public void handle(final IPayloadContext context) {
		context.enqueueWork(() -> ClientGameOpener.openGame(this));
	}
}
