package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.HashSet;
import java.util.Set;

import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class PerformMulliganMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<PerformMulliganMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "performmulliganmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, PerformMulliganMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), PerformMulliganMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private Set<Integer> cards;

	public PerformMulliganMessage(BlockPos pos, Set<Integer> cards) {
		super(pos);
		this.cards = cards;
	}

	@Override
	protected void encodeAdditional(FriendlyByteBuf buffer) {
		buffer.writeCollection(cards, (b, c) -> b.writeInt(c));
	}

	public static PerformMulliganMessage decode(final FriendlyByteBuf buffer) {
		return new PerformMulliganMessage(buffer.readBlockPos(),
				buffer.readCollection(i -> new HashSet<>(), b -> b.readInt()));
	}

	@Override
	protected boolean canAlwaysBeReceived() {
		return true;
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.performMulligan(sender.getUUID(), cards);
	}
}
