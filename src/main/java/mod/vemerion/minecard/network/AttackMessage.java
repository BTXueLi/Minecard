package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class AttackMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<AttackMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "attackmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, AttackMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), AttackMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private int attacker;
	private int target;

	public AttackMessage(BlockPos pos, int attacker, int target) {
		super(pos);
		this.attacker = attacker;
		this.target = target;
	}

	@Override
	protected void encodeAdditional(FriendlyByteBuf buffer) {
		buffer.writeInt(attacker);
		buffer.writeInt(target);
	}

	public static AttackMessage decode(final FriendlyByteBuf buffer) {
		return new AttackMessage(buffer.readBlockPos(), buffer.readInt(), buffer.readInt());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.attack(attacker, target);
	}
}
