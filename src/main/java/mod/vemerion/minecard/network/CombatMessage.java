package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.UUID;

import net.minecraft.network.FriendlyByteBuf;

public class CombatMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<CombatMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "combatmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, CombatMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), CombatMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private UUID attackerId;
	private int attackerCardId;
	private UUID targetId;
	private int targetCardId;

	public CombatMessage(UUID attackerId, int attackerCardId, UUID targetId, int targetCardId) {
		this.attackerId = attackerId;
		this.attackerCardId = attackerCardId;
		this.targetId = targetId;
		this.targetCardId = targetCardId;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeUUID(attackerId);
		buffer.writeInt(attackerCardId);
		buffer.writeUUID(targetId);
		buffer.writeInt(targetCardId);
	}

	public static CombatMessage decode(final FriendlyByteBuf buffer) {
		return new CombatMessage(buffer.readUUID(), buffer.readInt(), buffer.readUUID(), buffer.readInt());
	}

	@Override
	public void handle(GameClient client) {
		client.combat(attackerId, attackerCardId, targetId, targetCardId);
	}
}
